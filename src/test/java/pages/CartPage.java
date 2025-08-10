package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;

public class CartPage {
    private final AppiumDriver driver;

    private final By cartTitle = By.id("com.saucelabs.mydemoapp.android:id/productTV");
    private static final String PRODUCT_TITLE_ID = "com.saucelabs.mydemoapp.android:id/titleTV";
    private final By checkoutBtn = By.id("com.saucelabs.mydemoapp.android:id/cartBt");
    private final By removeItem = By.id("com.saucelabs.mydemoapp.android:id/removeBt");
    private final By noItemTitle = By.id("com.saucelabs.mydemoapp.android:id/noItemTitleTV");

    public CartPage(AppiumDriver driver) {
        this.driver = driver;
    }

    public void validateCartPage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartTitle));
    }

    public boolean isProductTitleDisplayed(String expectedTitle) {
        driver.findElement(new AppiumBy.ByAndroidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))" +
                        ".scrollIntoView(new UiSelector().resourceId(\"" + PRODUCT_TITLE_ID + "\").text(\"" + expectedTitle + "\"))"
        ));

        WebElement titleElement = driver.findElement(By.xpath(
                "//android.widget.TextView[@resource-id='" + PRODUCT_TITLE_ID + "' and @text='" + expectedTitle + "']"
        ));

        return titleElement.isDisplayed() && titleElement.getText().equals(expectedTitle);
    }

    public void clickProceedToCheckout() {
        driver.findElement(checkoutBtn).click();
    }

    public void clickRemoveItemInTheCart(String productName) {
        String remoteItemBtnXpath = "//android.widget.TextView[@resource-id='com.saucelabs.mydemoapp.android:id/titleTV' and @text='" + productName + "']" +
                "/ancestor::android.view.ViewGroup[2]" +
                "//android.widget.TextView[@resource-id='com.saucelabs.mydemoapp.android:id/removeBt']";

        // Use Android UIAutomator to scroll into view by the remove button XPath's text attribute or resourceId
        driver.findElement(
                new AppiumBy.ByAndroidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))" +
                                ".scrollIntoView(new UiSelector().resourceId(\"com.saucelabs.mydemoapp.android:id/removeBt\"))"
                )
        );

        // Then click the remove button via the dynamic XPath
        driver.findElement(By.xpath(remoteItemBtnXpath)).click();
    }

    public void validateNoItemsTitle() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(noItemTitle));
        assertTrue(driver.findElement(noItemTitle).isDisplayed());
    }

}
