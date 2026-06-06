Feature: Register User
  A user (Instructor or Student) wants to register to the TMS by providing required
  registration information. If successful, the user receives an acknowledgment. If information is
  incomplete, an error message is displayed.
  Scenario: User registration information is valid
    Given the user has provided valid registration information
    When the application command RegisterUser is invoked
    Then The user is registered
    And an acknowledgement message is displayed
  Scenario: User account information is invalid
    Given the user has provided invalid registration information
    When the application command RegisterUser is invoked
    Then an error message is displayed