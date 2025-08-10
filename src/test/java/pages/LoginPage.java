package pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class LoginPage {
    private final AppiumDriver driver;

    private final By loginTitle = By.id("com.saucelabs.mydemoapp.android:id/loginTV");
    private final By usernameTextBox = By.id("com.saucelabs.mydemoapp.android:id/nameET");
    private final By usernameErrorMessage = By.id("com.saucelabs.mydemoapp.android:id/nameErrorTV");
    private final By passwordTextBox = By.id("com.saucelabs.mydemoapp.android:id/passwordET");
    private final By loginBtn = By.xpath("//android.widget.Button[@content-desc=\"Tap to login with given credentials\"]");
    private final By errorMessage = By.id("com.saucelabs.mydemoapp.android:id/passwordErrorTV");

    public LoginPage(AppiumDriver driver) {
        this.driver = driver;
    }

    public void inputUsername(String username) {
        driver.findElement(usernameTextBox).sendKeys(username);
    }

    public void inputPassword(String password) {
        driver.findElement(passwordTextBox).sendKeys(password);
    }

    public void clickLoginButton() {
        try {
            driver.findElement(loginBtn).click();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void validateErrorMessage(String message) {
        String errorText = driver.findElement(errorMessage).getText();
        assertEquals(errorText, message, "Error message is not displayed");
    }

    public void validateUsernameErrorMessage(String message) {
        String errorText = driver.findElement(usernameErrorMessage).getText();
        assertEquals(errorText, message, "Error message is not displayed");
    }

    public void validateLoginTitle() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginTitle));
    }
}
