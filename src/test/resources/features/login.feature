Feature: Login functionality

  Background:
    Given user is on the homepage

  @login
  Scenario: Successful login
    When user enters valid username and password
    And user clicks login button
    Then user is redirected to the feed page

  @login
  Scenario Outline: Failed login attempts
    When user enters username "<username>" and password "<password>"
    And user clicks login button
    Then user sees error message "<message>"

    Examples:
      | username     | password     | message                    |
      | wronguser    | wrongpass    | Invalid credentials        |
      | validuser    |              | Password is required       |
      |              | validpass    | Username is required       |