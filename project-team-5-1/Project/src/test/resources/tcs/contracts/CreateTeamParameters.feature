Feature: Create Team Parameters
  An instructor wants to set up team parameters by providing input, which is
  validated by the system. If valid, the TMS confirms teams creation readiness. Otherwise, it
  displays an error message.
  Scenario: The Instructor provides valid parameters
    Given the instructor is signed in
    And the instructor has entered valid parameters
    When application command CreateTeamParameters is invoked
    And the parameters are added
    And an acknowledgement message is displayed
  Scenario: The instructor provides invalid parameters
    Given the instructor is signed in
    And the instructor has entered invalid parameters
    When application command CreateTeamParameters is invoked
    And an error message is displayed