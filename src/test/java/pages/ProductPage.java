package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;

public class ProductPage {

    private final AppiumDriver driver;

    private final By productTitle = By.id("com.saucelabs.mydemoapp.android:id/productTV");
    private final By cartText = By.id("com.saucelabs.mydemoapp.android:id/cartTV");
    private final By cartIcon = By.id("com.saucelabs.mydemoapp.android:id/cartIV");
    private final By itemNumberText = By.id("com.saucelabs.mydemoapp.android:id/noTV");
    private final By decreaseItemBtn = By.id("com.saucelabs.mydemoapp.android:id/minusIV");
    private static final String ADD_TO_CART_ID = "com.saucelabs.mydemoapp.android:id/cartBt";
    private final By addToCartBtn = By.id(ADD_TO_CART_ID);


    public ProductPage(AppiumDriver driver) {
        this.driver = driver;
    }

    public void validateProductPage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle));
    }

    public void scrollToAddToCartButton() {
        driver.findElement(
                new AppiumBy.ByAndroidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))" +
                                ".scrollIntoView(new UiSelector().resourceId(\"" + ADD_TO_CART_ID + "\"))"
                )
        );
        driver.findElement(addToCartBtn).click();
    }

    public void validateCartText(String expectedText) {
        String actualText = driver.findElement(cartText).getText();
        assertEquals(actualText, expectedText, "Text is not equal");
    }


    public void decreaseItemToAddTo(String itemNumber) {
        scrollToAddToCartButton();
        String currentText = driver.findElement(itemNumberText).getText();
        for (int i = Integer.parseInt(currentText); i >= Integer.parseInt(itemNumber); i--) {
            driver.findElement(decreaseItemBtn).click();
        }
    }

    public void validateAddToCartButtonIsDisabled() {
        boolean isDisabled = driver.findElement(addToCartBtn).isEnabled();
        assertFalse(isDisabled, "Add to cart button is not disabled");
    }


    public void clickCartIcon() {
        driver.findElement(cartIcon).click();
    }
}
