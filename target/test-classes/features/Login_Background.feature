Feature: Login on The Internet using Background
 
  Background:
    Given user opens Chrome browser
    And user is on The Internet login page
 
  Scenario: Valid login
    When user enters username "tomsmith" and password "SuperSecretPassword!"
    And user clicks login button
    Then success message should be displayed
 
  Scenario: Invalid login
    When user enters username "tomsmith" and password "wrong123"
    And user clicks login button
    Then error message should be displayed  