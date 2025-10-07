@Smoke2
Feature: Testing youtube website

  Scenario: Open youtube and search any video
    Given User opens youtube
    When User search any text
    | Field Name            | Value                            |
    | First Name            | Sabir                            |
    | Last Name             | Tahirli                          |
    | Email                 | test@gmail.com                   |
    | Description           | test                             |
    Then User clicks on search button


