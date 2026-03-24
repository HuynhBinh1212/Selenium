Feature: Create New Foreign Currency Transaction

  Background:
    Given User go on the BVBank login page
    When User enter valid "usertest7" into username field
    And User enter valid "Vccb1234" into password field
    And User click the Login button

  Scenario: Create successful New Foreign Currency Transaction
    Given User click menu create in menu page
    When User enter valid infor field
    And User click the Create button
    Then User should be create successfully
