Feature: Accept Student
  A liaison wants to accept new students by reviewing requests, selecting candidates,
  and adding them to the team. If the maximum team size is exceeded, an error message is
  displayed.
  Scenario: The liaison successfully adds new student(s) to the team
    Given the student is signed in
    And the student is a liaison
    And the student has selected one or more students to accept
    And the number of students does not exceed the team's maximum size
    When application command AcceptStudent is invoked
    Then the students are added to the team
    And each member is notified that they have been accepted
  Scenario: The liaison adds too many members
    Given the student is signed in
    And the student is a liaison
    And the student has selected one or more students to accept
    And the number of students exceeds the team's maximum size
    When application command AcceptStudent is invoked
    Then an error message is displayed