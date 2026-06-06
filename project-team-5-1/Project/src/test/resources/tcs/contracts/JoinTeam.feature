Feature: Join Team
  A student wants to join a team by viewing incomplete teams, selecting the desired
  ones, and being added as a candidate member. The TMS then returns to the operation menu
  with the student's status set to pending.
  Scenario: A student without a team requests to join a non-full team
    Given the student is signed in
    And the student has not already joined a team
    And the student has selected a team to join
    And the selected team is not full
    When application command JoinTeam is invoked
    Then the user is added to the team
    And the user is returned to the student operation choices menu