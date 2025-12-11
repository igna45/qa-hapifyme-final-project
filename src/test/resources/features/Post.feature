Feature: Create a new post on feed
  As a logged in user
  I want to post a status
  So that my friends can see it

  Background:
    Given user is logged in and on the feed page

  Scenario: Create a single text post
    When user writes a new post "Hello Post 1!"
    And user clicks on Post button
    Then the post "Hello Post 1!" should appear in the feed

  Scenario Outline: Create multiple posts
    When user writes a new post "<text>"
    And user clicks on Post button
    Then the post "<text>" should appear in the feed

    Examples:
      | text           |
      | Hello Post 2!  |
      | Hello Post 3!  |
