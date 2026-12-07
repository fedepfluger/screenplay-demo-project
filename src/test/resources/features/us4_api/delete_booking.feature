@Epic:4-API @US:4_BookingApi
Feature: Booking API - Delete booking

  DELETE /booking/{id} removes a booking and requires authorization. On success
  restful-booker answers 201 Created.

  Background:
    Given the client can call the booking API
    And a booking exists
    And the client has a valid token

  @TC:75 @smoke
  Scenario: Deleting with a valid token succeeds
    When the client deletes the booking authorized by "token"
    Then the response status code is 201
    And the response body contains "Created"

  @TC:76
  Scenario Outline: Deleting without valid authorization is forbidden
    When the client deletes the booking authorized by "<auth>"
    Then the response status code is 403
    And the response body contains "Forbidden"

    Examples:
      | auth          |
      | none          |
      | invalid token |
