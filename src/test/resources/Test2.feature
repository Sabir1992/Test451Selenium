@Smoke
Feature: Testing youtube website


  Scenario Outline: Open youtube and search any video
    Given User opens demoqa
    When User search any text
      | Field Name            | Value                     |
      | First Name            | <First Name>              |
      | Last Name             | <Last Name>               |
      | Email                 | <Email>                   |
      | Description           | <Description>             |
    Then User clicks on search button


    Examples:
    | First Name         | Last Name            | Email                   | Description                 |
    | Sabir              | Tahirli              | Email1@gmail.com        | Description Sabir           |
    | Lale               | Test Soyad           | Email2@gmail.com        | Description Lale            |
    | Kemale             | Test Soyad           | Email3@gmail.com        | Description Kemale          |
















