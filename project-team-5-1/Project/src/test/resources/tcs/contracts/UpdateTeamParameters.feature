Feature: Update Team Parameters
  An instructor wants to update team parameters, which are validated by the TMS. If
  valid, the system confirms teams creation readiness based on the new parameters. Otherwise,
  an error message is shown for invalid parameters
  Scenario: Instructor provides valid parameters
    Given the instructor is signed in
    And the instructor has entered valid parameters
    When the application command UpdateTeamParameters is invoked
    And the parameters are added
    And an acknowledgement message is displayed
  Scenario: Instructor provides invalid parameters
    Given the instructor is signed in
    And the instructor has entered invalid parameters
    When the application command UpdateTeamParameters is invoked
    And an error message is displayed
