Feature: Search user and view profile
  As a logged in user
  I want to search other users
  So that I can view their profiles and manage my settings

  Background:
    Given user is logged in and on the feed page for profile actions

  Scenario: Search an existing user and open profile
    When user searches for "Alexandra" in the top search bar
    And user selects the result containing "Alexandra"
    Then user should see profile page for user containing "Alexandra"

  Scenario: Update profile settings using data table
    When user opens own profile page
    And user updates profile settings:
      | setting    | value         |
      | first_name | Automation    |
      | last_name  | Student       |
      | about_me   | Just About Me |
    Then profile info should contain "Automation"
    And profile info should contain "Student"
    And profile info should contain "Just About Me"
