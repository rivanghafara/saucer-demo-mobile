package stepDefinitions;

import io.appium.java_client.AppiumDriver;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CartPage;
import pages.CatalogPage;
import pages.CheckoutPage;
import pages.ProductPage;
import support.DriverFactory;

import static org.junit.jupiter.api.Assertions.*;

public class CatalogSteps {
    private final AppiumDriver driver = DriverFactory.getDriver();
    private final CatalogPage catalogPage = new CatalogPage(driver);;
    private ProductPage productPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;

    @Then("I should see the catalog page")
    public void iShouldSeeTheCatalogPage() {
        catalogPage.validateCatalogTitle();
    }

    @Given("I am on the product catalog page")
    public void iAmOnTheProductCatalogPage() {
        catalogPage.validateCatalogTitle();
    }

    @When("I select the product {string}")
    public void iSelectTheProduct(String productName) {
        catalogPage.selectProduct(productName);
    }

    @Then("I should be navigate to product detail")
    public void iShouldBeNavigateToProductDetail() {
        productPage = new ProductPage(driver);
        productPage.validateProductPage();
    }

    @When("I tap the Add to Cart button")
    public void iTapTheAddToCartButton() {
        productPage.scrollToAddToCartButton();
    }

    @Then("the cart icon should display {string}")
    public void theCartIconShouldDisplay(String cartText) {
        productPage.validateCartText(cartText);
    }

    @When("I decrease product to add to {string}")
    public void iDecreaseProductToAddTo(String itemNumber) {
        productPage.decreaseItemToAddTo(itemNumber);
    }

    @Then("I should see Add to cart button is disabled")
    public void iShouldSeeAddToCartButtonIsDisabled() {
        productPage.validateAddToCartButtonIsDisabled();
    }

    @When("I click cart icon")
    public void iClickCartIcon() {
        productPage.clickCartIcon();
    }

    @Then("I should be navigate to cart detail")
    public void iShouldBeNavigateToCartDetail() {
        cartPage = new CartPage(driver);
        cartPage.validateCartPage();
    }

    @And("I should see {string} in the cart")
    public void iShouldSeeTheProductInTheCart(String expectedTitle) {
        boolean isDisplayed = cartPage.isProductTitleDisplayed(expectedTitle);
        assertTrue(isDisplayed, "Expected product '" + expectedTitle + "' was not found in the cart.");
    }

    @And("I tap the proceed to checkout button")
    public void iTapTheProceedToCheckoutButton() {
        cartPage.clickProceedToCheckout();
    }


    @Then("I should be navigate to checkout detail")
    public void iShouldBeNavigateToCheckoutDetail() {
        checkoutPage = new CheckoutPage(driver);
        checkoutPage.validateCheckoutPage();
    }

    @When("I click to payment button")
    public void iClickToPaymentButton() {
       checkoutPage.scrollToAndClickPaymentButton();
    }

    @Then("I should see errors message in mandatory fields")
    public void iShouldSeeErrorsMessageInMandatoryFields() {
        checkoutPage.validateAllMandatoryErrors();
    }

    @When("I click remove item {string} in the cart")
    public void iClickRemoveItemInTheCart(String productName) {
        cartPage.clickRemoveItemInTheCart(productName);
    }

    @Then("I should see empty cart")
    public void iShouldSeeEmptyCart() {
        cartPage.validateNoItemsTitle();
    }

    @When("I click the sort icon")
    public void iClickTheSortIcon() {
        catalogPage.clickSortIcon();
    }

    @And("I select to sort by price ascending")
    public void iSelectToSortByPriceAscending() {
        catalogPage.selectSortByPriceAscending();
    }

    @Then("I should see the product {string} at the top")
    public void iShouldSeeTheProductAtTheTop(String productName) {
        catalogPage.validateFirstCatalog(productName);
    }
}
