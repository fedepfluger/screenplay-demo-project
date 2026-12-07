@Epic:4-API @US:4_BookingApi
Feature: Booking API - Partial update booking (PATCH)

  PATCH /booking/{id} updates only the fields sent and requires the same
  authorization as PUT. The body is small, so it is built from a table.

  Background:
    Given the client can call the booking API
    And a booking exists
    And the client has a valid token

  @TC:73 @smoke
  Scenario: Patching a single field with a valid token succeeds
    When the client partially updates the booking authorized by "token" with:
      | firstname | Jimmy |
    Then the response status code is 200
    And the response satisfies the "partial_update_booking" contract
    And the response field "firstname" equals "Jimmy"

  @TC:74
  Scenario Outline: Patching without valid authorization is forbidden
    When the client partially updates the booking authorized by "<auth>" with:
      | firstname | Jimmy |
    Then the response status code is 403
    And the response body contains "Forbidden"

    Examples:
      | auth          |
      | none          |
      | invalid token |
