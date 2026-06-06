Feature: Remove Team Member
  An instructor wants to remove a member from a team by selecting the team,
  choosing the member, and the TMS updates the team, notifies the removed member, and
  returns to the operation menu.
  Scenario: An instructor removes a member from a team
    Given the instructor is signed in
    And the instructor has selected a member to remove
    When the application command RemoveTeamMember is invoked
    Then the student is removed from the selected team
    And notify the removed member
    And the user is returned to the instructor's operation menu