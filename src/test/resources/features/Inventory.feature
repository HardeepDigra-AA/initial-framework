Feature: Dashboard & Product Sorting Validation

  Background:
    Given User is on the SauceDemo login page
    And User is logged in as standard user

  @Positive @Dashboard
  Scenario: Validate products listing page loads correctly
    Then User should be redirected to the "Products" dashboard page
    And User should see that products grid contains item "Sauce Labs Backpack"
    And User should see that products grid contains item "Sauce Labs Bolt T-Shirt"

  @Boundary @Sorting
  Scenario Outline: Validate product sorting functionality
    When User selects product sort option "<sorting_option>"
    Then Products list should be sorted correctly by "<criteria>"

    Examples:
      | sorting_option      | criteria             |
      | Name (A to Z)       | alphabetical_asc     |
      | Name (Z to A)       | alphabetical_desc    |
      | Price (low to high) | price_asc            |
      | Price (high to low) | price_desc           |
