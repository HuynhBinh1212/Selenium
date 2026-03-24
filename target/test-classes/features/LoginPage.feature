Feature: Login Page
Background: Go to login url
  Given User go on the BVBank login page

  Scenario: Create successful New Foreign Currency Transaction
    When User enter valid into field username and password
      |username|password|
      |usertest8|Vccb1234|
    And User click the Login button
    Then User should be logged in successfully to the BVBank portal

  Scenario: Create fail New Foreign Currency Transaction
   When User go on the BVBank login page and insert username empty
    #When User enter valid into field username and password
      |username|password|
      | |Vccb1234 |
    And User click the Login button
    Then User should be logged in successfully to the BVBank portal

  Scenario: Create fail New Foreign Currency Transactions
    When User go on the BVBank login page and insert password empty
      |username|password|
      |usertest8| |
    And User click the Login button
    Then User should be logged in successfully to the BVBank portal

