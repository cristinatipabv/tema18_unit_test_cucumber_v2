Feature: Feed functionality

  Background:
    Given user is logged in

  @feed
  Scenario: User can view the feed page
    When user navigates to the feed page
    Then user sees the feed content
    And user can see multiple posts

  @feed
  Scenario: User creates a new post
    When user creates a new post with content "Test post from Cucumber"
    Then the new post should appear in the feed