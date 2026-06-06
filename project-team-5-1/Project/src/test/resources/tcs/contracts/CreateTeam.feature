Feature: Create Team
  A student wants to create a new team by selecting the option, providing a name and
  student list, which the TMS validates. If valid, the team is added; otherwise, appropriate error
  messages are displayed for duplicates or conflicts.
  Scenario: A team is successfully created
    Given the student is signed in
    And the team name and member list is valid
    When the application command CreateTeam is invoked
    Then the team is created
    And the user is returned to the student operation choices menu
  Scenario: A proposed team is invalid
    Given the student is signed in
    And the team name or member list is invalid
    When the application command CreateTeam is invoked
    And an error message is displayed