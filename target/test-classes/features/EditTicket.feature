Feature: Create New Foreign Currency Transaction

  Background:
    Given User go on the BVBank login page
    When User enter valid "usertest7" into username field
    And User enter valid "Vccb1234" into password field
    And User click the Login button

  Scenario: Create successful New Foreign Currency Transaction
    Given User click menu processing in menu page
    And User click first ticket in list ticket
    When User edit valid infor field
    And User click button resend ticket
    Then User should be edit successfully
