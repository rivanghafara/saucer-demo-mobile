Feature: Login

  Background:
    Given I am on Sauce Labs Demo app login page

  @Positive @TMO-01
  Scenario: Login with correct credentials
    When I enter a valid username "bod@example.com" and password "10203040"
    And I tap the login button
    Then I should see the catalog page

  @Positive @TMO-02
  Scenario: Login with correct credentials and logout
    When I enter a valid username "bod@example.com" and password "10203040"
    And I tap the login button
    Then I should see the catalog page
    Then I tap the logout button

  @Negative @TMO-03
  Scenario: Login with incorrect credentials
    When I enter a valid username "invalidUser" and password "invalidPassword"
    And I tap the login button
    Then I should see error message "Invalid username/password"

  @Negative @TMO-04
  Scenario: Login with empty username and password
    When I enter a valid username "" and password ""
    And I tap the login button
    Then I should see error message "Username is required" under username field

  @Negative @TMO-05
  Scenario: Login with locked account
    When I enter a valid username "alice@example.com" and password "10203040"
    And I tap the login button
    Then I should see error message "Sorry this user has been locked out."
