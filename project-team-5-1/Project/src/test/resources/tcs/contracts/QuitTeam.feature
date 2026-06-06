Feature: Quit Team
  A student wants to quits a team by selecting it and choosing to leave. The TMS
  updates their status, notifies them of the removal, and returns to the operation menu.
  Scenario: A student quits a team
    Given the quitting student is signed in
    And the quitting student is a member of the selected team
    When the application command QuitTeam is invoked
    Then the student is removed from the selected team
    And the student is notified
    And the user is returned to the operation choices menu