Feature: Product

  Background:
    Given I am on the product catalog page

  @Positive @TMO-06
  Scenario: Add a product to cart from product list
    When I select the product "Sauce Labs Backpack"
    Then I should be navigate to product detail
    When I tap the Add to Cart button
    Then the cart icon should display "1"

  @Positive @TMO-07
  Scenario: Add a product to cart from product list and remove it
    When I select the product "Sauce Labs Backpack"
    Then I should be navigate to product detail
    When I tap the Add to Cart button
    Then the cart icon should display "1"
    When I click cart icon
    Then I should be navigate to cart detail
    And I should see "Sauce Labs Backpack" in the cart
    When I click remove item "Sauce Labs Backpack" in the cart
    Then I should see empty cart

  @Positive @TMO-08
  Scenario: Sort products from the cheapest
    When I click the sort icon
    And I select to sort by price ascending
    Then I should see the product "Sauce Labs Onesie" at the top

  @Negative @TMO-09
  Scenario: Unable to add product to cart if less than 1
    When I select the product "Sauce Labs Backpack"
    Then I should be navigate to product detail
    When I decrease product to add to "0"
    Then I should see Add to cart button is disabled

  @Negative @TMO-10
  Scenario: User cannot proceed to payment without filling mandatory checkout information
    When I select the product "Sauce Labs Backpack"
    Then I should be navigate to product detail
    When I tap the Add to Cart button
    Then the cart icon should display "1"
    When I click cart icon
    Then I should be navigate to cart detail
    And I should see "Sauce Labs Backpack" in the cart
    And I tap the proceed to checkout button
    And I should be navigate to login page
    When I enter a valid username "bod@example.com" and password "10203040"
    And I tap the login button
    Then I should be navigate to checkout detail
    When I click to payment button
    Then I should see errors message in mandatory fields