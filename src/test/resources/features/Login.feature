Feature: Login Functionality

  Background:
    Given User is on the SauceDemo login page

  @Positive @Smoke
  Scenario: Success login with valid credentials
    When User enters username "standard_user" and password "secret_sauce"
    And User clicks the login button
    Then User should be redirected to the "Products" dashboard page

  @Negative
  Scenario Outline: Failed login with invalid or missing credentials
    When User enters username "<username>" and password "<password>"
    And User clicks the login button
    Then User should see error message containing "<expected_error>"

    Examples:
      | username        | password     | expected_error                                            |
      | locked_out_user | secret_sauce | Epic sadface: Sorry, this user has been locked out.       |
      | invalid_user    | secret_sauce | Epic sadface: Username and password do not match any user |
      | standard_user   | wrong_pwd    | Epic sadface: Username and password do not match any user |
      |                 | secret_sauce | Epic sadface: Username is required                        |
      | standard_user   |              | Epic sadface: Password is required                        |
