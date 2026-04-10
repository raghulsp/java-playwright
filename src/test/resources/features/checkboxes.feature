@ui
Feature: Checkboxes page

  Background:
    Given the user navigates to the checkboxes page

  Scenario: Page displays exactly two checkboxes
    Then the page contains 2 checkboxes

  Scenario: First checkbox is unchecked by default
    Then checkbox 1 is unchecked

  Scenario: Second checkbox is checked by default
    Then checkbox 2 is checked

  Scenario: Checking the first checkbox makes it checked
    When the user checks checkbox 1
    Then checkbox 1 is checked

  Scenario: Unchecking the second checkbox makes it unchecked
    When the user unchecks checkbox 2
    Then checkbox 2 is unchecked
