Feature: Add Team Member
  An instructor wants to add a student to a team by selecting the team and choosing
  the student from a list. The TMS updates the team, notifies the new member, and returns to the
  operation menu. If the student is already a member or the team is full, an error message is
  shown.
  Scenario: A student with no team is added to a non-full team
    Given the instructor is signed in
    And the instructor has selected a team to add to
    And the instructor has selected a student to be added
    And the selected student has not already joined a team
    And the selected team is not full
    When the application command AddTeamMember is invoked
    Then the students are added to the team
    And the student is notified
    And the user is returned to the instructor's operation menu
  Scenario: The selected student is already a member of a team
    Given the instructor is signed in
    And the instructor has selected a team to add to
    And the instructor has selected a student to be added
    And the selected student has already joined a team
    And the selected team is not full
    When the application command AddTeamMember is invoked
    Then an error message is displayed
  Scenario: The selected team is full
    Given the instructor is signed in
    And the instructor has selected a team to add to
    And the instructor has selected a student to be added
    And the selected student has not already joined a team
    And the selected team is full
    When the application command AddTeamMember is invoked
    Then an error message is displayed
