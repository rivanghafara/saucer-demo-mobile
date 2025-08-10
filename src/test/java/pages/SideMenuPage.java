package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SideMenuPage {
    private AppiumDriver driver;

    private final By hamburgerMenuBtn = By.xpath("//android.widget.ImageView[@content-desc=\"View menu\"]");
    private final By loginMenuBtn = By.xpath("//android.widget.TextView[@content-desc=\"Login Menu Item\"]");
    private final By logoutMenuBtn = By.xpath("//android.widget.TextView[@content-desc=\"Logout Menu Item\"]");
    private final By confirmLogoutBtn = By.xpath("//android.widget.Button[@resource-id=\"android:id/button1\"]");

    public SideMenuPage(AppiumDriver driver) {
        this.driver = driver;
    }

    public void openSideMenu() {
        driver.findElement(hamburgerMenuBtn).click();
    }

    public void scrollToAndClickLogin() {
        driver.findElement(
                new AppiumBy.ByAndroidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))" +
                                ".scrollIntoView(new UiSelector().text(\"Log In\"))"
                )
        ).click();
    }

    public void scrollToAndClickLogout() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.findElement(
                new AppiumBy.ByAndroidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))" +
                                ".scrollIntoView(new UiSelector().text(\"Log Out\"))"
                )
        ).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(confirmLogoutBtn));
        driver.findElement(confirmLogoutBtn).click();
    }
}
