@ui
Feature: Login functionality

Scenario: Successful login with valid credentials
  Given user is on login page
  When user enters valid credentials
  And clicks on login button
  Then user should be navigated to home page
