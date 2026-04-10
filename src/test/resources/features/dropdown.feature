@ui
Feature: Dropdown page

  Background:
    Given the user navigates to the dropdown page

  Scenario: Default selection is the placeholder option
    Then the selected label contains "Please select an option"

  Scenario: Selecting Option 1 by label
    When the user selects the option with label "Option 1"
    Then the selected label is "Option 1"

  Scenario: Selecting Option 2 by label
    When the user selects the option with label "Option 2"
    Then the selected label is "Option 2"

  Scenario: Selecting by value resolves correctly
    When the user selects the option with value "1"
    Then the selected value is "1"
