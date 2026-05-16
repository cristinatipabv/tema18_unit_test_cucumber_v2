Feature: Profile functionality

  Background:
    Given user is logged in

  @profile
  Scenario: User can view their profile
    When user navigates to profile page
    Then user sees their profile information
    And user sees username "testuser"

  @profile @data-table
  Scenario: User updates profile using Data Table
    When user navigates to profile page
    And user updates profile with the following data:
      | field      | value                            |
      | bio        | Passionate automation tester     |
      | location   | Bucharest, Romania               |
      | website    | https://hapifyme.ro              |
      | interests  | Testing, Cucumber, Selenide      |
    Then profile should be updated successfully