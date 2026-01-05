Feature: Login API Validation

  Scenario: Successful login
    Given user has login payload
    When user calls "LoginAPI" with "POST" request
    Then response status code should be 200
    And token should be present in response

  @gitTest
  Scenario: Dummy test for Git
    Given I open application

  @gitTest
  Scenario: Dummy test for Git
    Given I open application