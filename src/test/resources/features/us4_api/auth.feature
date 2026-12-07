@Epic:4-API @US:4_BookingApi
Feature: Booking API - Authentication

  The /auth endpoint has only two fields, so each request is built from a small
  table in the scenario itself (the low-code path for few fields).

  Credentials are never written here: "valid" resolves the configured value at
  runtime (api.auth.<field> / API_AUTH_<FIELD>), exactly like the UI suite.

  Background:
    Given the client can call the booking API

  @TC:40 @smoke
  Scenario: Valid credentials return a token
    When the client requests a token with:
      | username | valid |
      | password | valid |
    Then the response status code is 200
    And the response satisfies the "auth" contract
    And an authentication token is returned

  @TC:41
  Scenario: A wrong password is rejected
    When the client requests a token with:
      | username | valid |
      | password | wrong |
    Then the response status code is 200
    And the response body contains "Bad credentials"

  @TC:42
  Scenario: A missing mandatory password is rejected
    When the client requests a token with:
      | username | valid |
    Then the response status code is 200
    And the response body contains "Bad credentials"

  @TC:43
  Scenario: Empty credentials are rejected
    When the client requests a token with:
      | username | empty |
      | password | empty |
    Then the response status code is 200
    And the response body contains "Bad credentials"

  @TC:44
  Scenario: A null mandatory field is rejected
    When the client requests a token with:
      | username | valid |
      | password | null  |
    Then the response status code is 200
    And the response body contains "Bad credentials"
