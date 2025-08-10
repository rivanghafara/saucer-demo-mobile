package support;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.URL;

public class DriverFactory {
    private static AppiumDriver driver;

    public static void initDriver() {
        if (!AppiumServerUtil.isAppiumServerRunning("http://127.0.0.1:4723")) {
            throw new RuntimeException("Appium server is not running. Please start it before running the test.");
        }

        try {
            DesiredCapabilities caps = new DesiredCapabilities();

            caps.setCapability("platformName", "Android");
            caps.setCapability("appium:automationName", "UiAutomator2");
            caps.setCapability("appium:deviceName", "sdk_gphone64_x86_64");
            caps.setCapability("appium:platformVersion", "14");
            caps.setCapability("appium:udid", "emulator-5554");
            caps.setCapability("appium:appPackage", "com.saucelabs.mydemoapp.android");
            caps.setCapability("appium:appActivity", "com.saucelabs.mydemoapp.android.view.activities.SplashActivity");
//            caps.setCapability("newCommandTimeout", 300);

            driver = new AppiumDriver(new URL("http://127.0.0.1:4723"), caps);

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to initialize Appium driver");
        }
    }

    public static AppiumDriver getDriver() {
        if (driver == null) {
            initDriver();
        }
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}