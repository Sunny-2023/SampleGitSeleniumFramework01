Feature: ErrorValidation On Login

  @ErrorValidation
  Scenario Outline: I want to check invalid login scenario.
    Given I landed on the Landing page of e-commerce
    When Logged in with username <username> and password <password>
    Then I verify the error Message with message "Incorrect email or password."
    Examples:
          |username|password|
          | kishan@gmail.com  |    Jinal@12345    |
          |    jinal1@gmail.com    |   Jinal@12345     |