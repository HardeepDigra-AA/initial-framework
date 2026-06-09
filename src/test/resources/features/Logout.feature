Feature: Logout Functionality

  Background:
    Given User is on the SauceDemo login page
    And User is logged in as standard user

  @Positive @Logout
  Scenario: Success logout from sidebar navigation menu
    When User logs out of the application
    Then User should be redirected back to the login page
