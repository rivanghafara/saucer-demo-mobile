package stepDefinitions;

import io.appium.java_client.AppiumDriver;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CatalogPage;
import pages.LoginPage;
import support.DriverFactory;

public class LoginSteps {
    private final AppiumDriver driver = DriverFactory.getDriver();
    private CatalogPage catalogPage;
    private final LoginPage loginPage = new LoginPage(driver);;

    @Given("I am on Sauce Labs Demo app login page")
    public void iAmOnSauceLabsDemoAppLoginPage() {
        catalogPage = new CatalogPage(driver);
        catalogPage.validateCatalogTitle();
        catalogPage.navigateToLogin();
    }

    @When("I enter a valid username {string} and password {string}")
    public void iEnterAValidUsernameAndPassword(String username, String password) {
        loginPage.inputUsername(username);
        loginPage.inputPassword(password);
    }

    @And("I tap the login button")
    public void iTapTheLoginButton() {
        loginPage.clickLoginButton();
    }


    @Then("I should see error message {string}")
    public void iShouldSeeErrorMessage(String message) {
        loginPage.validateErrorMessage(message);
    }

    @Then("I should see error message {string} under username field")
    public void iShouldSeeErrorMessageUnderUsernameField(String message) {
        loginPage.validateUsernameErrorMessage(message);
    }

    @And("I should be navigate to login page")
    public void iShouldBeNavigateToLoginPage() {
        loginPage.validateLoginTitle();
    }
}
