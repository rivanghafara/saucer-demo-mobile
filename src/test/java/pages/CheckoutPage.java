package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CheckoutPage {

    private final AppiumDriver driver;

    private final By checkoutTitle = By.id("com.saucelabs.mydemoapp.android:id/checkoutTitleTV");
    private final String PAYMENT_BTN_ID = "com.saucelabs.mydemoapp.android:id/paymentBtn";
    private final By paymentBtn = By.id(PAYMENT_BTN_ID);

    public CheckoutPage(AppiumDriver driver) {
        this.driver = driver;
    }

    public void validateCheckoutPage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(checkoutTitle));
    }

    public void scrollToAndClickPaymentButton() {
        driver.findElement(new AppiumBy.ByAndroidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))" +
                        ".scrollIntoView(new UiSelector().resourceId(\"" + PAYMENT_BTN_ID + "\"))"
        ));

        driver.findElement(paymentBtn).click();
    }

    public void validateAllMandatoryErrors() {
        String ERROR_PREFIX = "Please provide";
        List<WebElement> errors = driver.findElements(By.xpath("//android.widget.TextView[starts-with(@text, '" + ERROR_PREFIX + "')]"));

        if (errors.isEmpty()) {
            throw new AssertionError("No error messages found with prefix: " + ERROR_PREFIX);
        }

        for (WebElement error : errors) {
            String text = error.getText();
            if (!text.startsWith(ERROR_PREFIX)) {
                throw new AssertionError("Unexpected error text: " + text);
            }
        }
    }
}
