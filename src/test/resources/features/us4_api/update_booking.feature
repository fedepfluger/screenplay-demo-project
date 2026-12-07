@Epic:4-API @US:4_BookingApi
Feature: Booking API - Update booking (PUT)

  PUT /booking/{id} replaces a booking and requires authorization: a token
  cookie (from /auth) or HTTP Basic. Credentials are never written here - "token"
  uses the token the client obtained, "basic" resolves the configured value.

  Background:
    Given the client can call the booking API
    And a booking exists
    And the client has a valid token

  @TC:70 @smoke
  Scenario Outline: A full replacement with valid authorization succeeds
    When the client replaces the booking from the "valid" request authorized by "<auth>"
    Then the response status code is 200
    And the response satisfies the "update_booking" contract

    Examples:
      | auth  |
      | token |
      | basic |

  @TC:71
  Scenario Outline: A replacement without valid authorization is forbidden
    When the client replaces the booking from the "valid" request authorized by "<auth>"
    Then the response status code is 403
    And the response body contains "Forbidden"

    Examples:
      | auth          |
      | none          |
      | invalid token |

  @TC:72
  Scenario: A replacement missing a mandatory field is a bad request
    When the client replaces the booking from the "valid" request removing "firstname" authorized by "token"
    Then the response status code is 400
    And the response body contains "Bad Request"
