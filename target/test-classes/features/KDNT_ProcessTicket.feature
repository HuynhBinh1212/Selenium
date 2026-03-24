Feature: KDNT Approve Ticket

  Background:
    Given User go on the BVBank login page
    And User enter valid "usertest11" into username field and "Vccb1234" into password field
    And User click the Login button

  Scenario: Create successful New Foreign Currency Transaction
    When User click approved ticket in list ticket
    And User click button processing in detail ticket
    Then User should see an message processing successfully