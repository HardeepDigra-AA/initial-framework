Feature: Checkout Process

  Background:
    Given User is on the SauceDemo login page
    And User is logged in as standard user

  @Positive @Checkout @Smoke
  Scenario: Success complete end-to-end checkout flow
    When User adds product "Sauce Labs Backpack" to the cart
    And User clicks on shopping cart icon
    And User clicks checkout on the cart page
    And User enters checkout information "John" "Doe" "90210" and clicks continue
    Then User should be on step two checkout overview page
    And Checkout summary items total should contain "$29.99"
    When User clicks checkout finish button
    Then Checkout completion screen should display "Thank you for your order!"

  @Negative @Checkout
  Scenario Outline: Failed checkout due to missing inputs
    When User adds product "Sauce Labs Backpack" to the cart
    And User clicks on shopping cart icon
    And User clicks checkout on the cart page
    And User enters checkout information "<firstName>" "<lastName>" "<zipCode>" and clicks continue
    Then Checkout step one should display error message "<expected_error>"

    Examples:
      | firstName | lastName | zipCode | expected_error                 |
      |           | Doe      | 90210   | Error: First Name is required  |
      | John      |          | 90210   | Error: Last Name is required   |
      | John      | Doe      |         | Error: Postal Code is required |
