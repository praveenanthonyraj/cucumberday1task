#Author: your.praveen@your.domain.com
Feature: Mobile purchase

  Scenario: Mobile purchase
    Given user launches flipkart application
    And user login into flipkart
    When User search the mobile
    And User choose the mobile and doing payments
    Then user receive order confrimation message

  Scenario: Mobile purchase  one dim list
    Given user launches flipkart application
    And user login into flipkart
    When User search the mobile by using one dim list
      | samsung |
      | iphone  |
      | realme  |
    And User choose the mobile and doing payments
    Then user receive order confrimation message

  Scenario: Mobile purchase one dim map
    Given user launches flipkart application
    And user login into flipkart
    When User search the mobile by using one dim map
      | phone1 | samsung |
      | phone2 | vivo    |
      | phone3 | iphone  |
    And User choose the mobile and doing payments
    Then user receive order confrimation message

  Scenario Outline: All Mobiles
    Given user launches flipkart application
    And user login into flipkart
    When User search the mobile "<Phones>"
    And User choose the mobile and doing payments
    Then user receive order confrimation message

    Examples: 
      | Phones  |
      | samsung |
      | vivo    |
      | iphone  |
