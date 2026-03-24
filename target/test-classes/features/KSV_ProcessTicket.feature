Feature: KSV Approve Ticket

  Background:
    Given User go on the BVBank login page
    And User enter valid "usertest8" into username field and "Vccb1234" into password field
    And User click the Login button

  Scenario: Create successful New Foreign Currency Transaction
    When User click ticket in list ticket
    And User click button approve in detail ticket
    Then User should see an message processing successfully

  Scenario: KSV reject successful ticket
    When User click ticket in list ticket
    And User click button reject in detail ticket
    Then User should see an message reject processing successfully
