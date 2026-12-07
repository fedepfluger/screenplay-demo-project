@Epic:4-API @US:4_BookingApi
Feature: Booking API - Get booking by id

  GET /booking/{id} returns a single booking. The dataset rotates, so each
  scenario first creates the booking it reads back.

  Background:
    Given the client can call the booking API
    And a booking exists

  @TC:63 @smoke
  Scenario: An existing booking is returned and matches the contract
    When the client gets the existing booking
    Then the response status code is 200
    And the response satisfies the "get_booking" contract

  @TC:64
  Scenario: An existing booking can be returned as XML
    When the client gets the existing booking accepting "application/xml"
    Then the response status code is 200
    And the response body contains "<booking>"
    And the response body contains "<firstname>"

  @TC:65
  Scenario: A booking that does not exist returns not found
    When the client gets a booking that does not exist
    Then the response status code is 404
    And the response body contains "Not Found"
