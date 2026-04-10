@ui
Feature: Login page

  Background:
    Given the user navigates to the login page

  Scenario: Successful login with valid credentials
    When the user logs in with username "tomsmith" and password "SuperSecretPassword!"
    Then the secure area heading contains "Welcome to the Secure Area"

  Scenario: Login fails with an invalid password
    When the user logs in with username "tomsmith" and password "wrongpassword"
    Then the flash message contains "Your password is invalid!"

  Scenario: Login fails with an invalid username
    When the user logs in with username "invaliduser" and password "SuperSecretPassword!"
    Then the flash message contains "Your username is invalid!"

  Scenario: Logout from the secure area
    When the user logs in with username "tomsmith" and password "SuperSecretPassword!"
    And the user clicks logout
    Then the flash message contains "You logged out of the secure area!"
