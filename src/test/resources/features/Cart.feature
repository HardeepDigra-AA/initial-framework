Feature: Shopping Cart Functionality

  Background:
    Given User is on the SauceDemo login page
    And User is logged in as standard user

  @Positive @Cart @test
  Scenario: Add product to cart and verify cart badge
    When User adds product "Sauce Labs Backpack" to the cart
    Then Shopping cart badge count should be 1
    And User clicks on shopping cart icon
    Then User should see "Sauce Labs Backpack" in the basket

  @Positive @Cart @test
  Scenario: Remove product from cart and check badge count
    When User adds product "Sauce Labs Backpack" to the cart
    And User adds product "Sauce Labs Bike Light" to the cart
    Then Shopping cart badge count should be 2
    When User removes product "Sauce Labs Backpack" from the products page
    Then Shopping cart badge count should be 1
    And User clicks on shopping cart icon
    And User removes product "Sauce Labs Bike Light" from the cart page
    Then Shopping cart badge count should be 0
