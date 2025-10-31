Feature: Login with TDD

  @TDD
  Scenario Outline: Login with TDD
    Given User is on login page
    When User input <username> and <password>
    And User click login button
    Then User get verify login result

    Examples:
      | username | password | results |
      | John | Demo | Passed |
      | John | invalidpass | Failed |
      | invalidusername | Demo | Failed |