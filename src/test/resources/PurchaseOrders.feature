Feature: Purchase the Order from E-Commerce Website

  Background:
    Given I landed on the Landing page of e-commerce

  @Regression
  Scenario Outline: I want to purchase all items mentioned in example
    Given Logged in with username <username> and password <password>
    When I add the products <products> list
    And Checkout the products and submit the order
    Then I verify the status of the order with message "Thankyou for the order."
    Examples:
          |username|password|products|
          | kishan@gmail.com  |    Jinal@123    |    IPHONE 13 PRO,ZARA COAT 3   |
          |    jinal1@gmail.com    |   Jinal@123     |     ZARA COAT 3,   |