Feature: Login in hapifyMe
  As a registered user
  I want to log in to hapifyMe
  So that I can see my feed

  Background:
    Given user opens login page "https://test.hapifyme.com/login_register.php"

  Scenario: Successful login with valid credentials
    When user enters email "alexandraigna90@gmail.com"
    And user enters password "Parola123!"
    And user clicks on login button
    Then user should be redirected to "index.php"
    And user should see the feed

  Scenario Outline: Unsuccessful login with invalid credentials
    When user enters email "<email>"
    And user enters password "<password>"
    And user clicks on login button
    Then user should see login error message "Email or password was incorrect"

    Examples:
      | email                      | password         |
      | invalid.user@test.com      | somePass123      |
      | alexandraigna90@gmail.com  | WrongPassword123 |
