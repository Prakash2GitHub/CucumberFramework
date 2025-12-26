Feature: login functionality

  Scenario: valid login
    Given user should be on login page
    When user enters valid credentials
    Then user should navigated to home page
    And user can see the logout option

  Scenario: Invalid login
    Given user should be on login page
    When user enters Invalid credentials
    Then user should navigated to login page
    And user can see the error message