Feature: ModifyTeamParameters
  An instructor wants to modifies a specific team parameters by selecting the team,
  editing its details, and having the TMS validate and update them. If the parameters are invalid,
  an error message is displayed.
  Scenario: Instructor provides valid parameters
    Given the instructor is signed in
    And the instructor has entered valid parameters
    When the application command ModifyTeamParameters is invoked
    And the parameters are added
  Scenario: Instructor provides invalid parameters
    Given the instructor is signed in
    And the instructor has entered invalid parameters
    When the application command ModifyTeamParameters is invoked
    And an error message is displayed

