package stepDefinitions;

import io.appium.java_client.AppiumDriver;
import io.cucumber.java.en.Then;
import pages.SideMenuPage;
import support.DriverFactory;

public class SideMenuSteps {
    private final AppiumDriver driver = DriverFactory.getDriver();
    private final SideMenuPage sideMenuPage = new SideMenuPage(driver);

    @Then("I tap the logout button")
    public void iTapTheLogoutButton() {
        sideMenuPage.openSideMenu();
        sideMenuPage.scrollToAndClickLogout();
    }
}
