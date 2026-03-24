Feature: PTNKDV Approve Ticket

  Background:
    Given User go on the BVBank login page
    When User enter valid "usertest10" into username field
    And User enter valid "Vccb1234" into password field
    And User click the Login button
    Then User should be logged in successfully to the BVBank portal

  Scenario: PTNKDV approve successful ticket
    Given User click menu processing in menu page
    When User click ticket in list ticket
    And User click button approve in detail ticket
    Then User should see an message processing successfully
