package pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

import static org.junit.jupiter.api.Assertions.*;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CatalogPage {

    private final AppiumDriver driver;
    private final SideMenuPage sideMenuPage;

    private final By productTitle = By.xpath("//android.widget.TextView[@content-desc=\"title\"]");
    private final By sortIcon = By.id("com.saucelabs.mydemoapp.android:id/sortIV");
    private final By sortPriceAsc = By.id("com.saucelabs.mydemoapp.android:id/priceAscCL");
    private final By firstProductTitle = By.xpath("//androidx.recyclerview.widget.RecyclerView[@content-desc='Displays all products of catalog']/android.view.ViewGroup[1]//android.widget.TextView[@resource-id='com.saucelabs.mydemoapp.android:id/titleTV']");

    public CatalogPage(AppiumDriver driver) {
        this.driver = driver;
        this.sideMenuPage = new SideMenuPage(driver);
    }

    public void validateCatalogTitle() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle));
        assertTrue(driver.findElement(productTitle).isDisplayed(), "Product title is visible");
    }

    public void navigateToLogin() {
        sideMenuPage.openSideMenu();
        sideMenuPage.scrollToAndClickLogin();
    }

    public void selectProduct(String productName) {
        driver.findElement(By.xpath(
                "//android.widget.TextView[@content-desc='Product Title' and @text='" + productName + "']" +
                        "/..//android.widget.ImageView[@content-desc='Product Image']"
        )).click();
    }

    public void clickSortIcon() {
        driver.findElement(sortIcon).click();
    }

    public void selectSortByPriceAscending() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(sortPriceAsc));
        driver.findElement(sortPriceAsc).click();
    }

    public void validateFirstCatalog(String productName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String productText = wait.until(ExpectedConditions.visibilityOfElementLocated(firstProductTitle)).getText();
        assertEquals(productName, productText, "Product is not the same");
    }
}
