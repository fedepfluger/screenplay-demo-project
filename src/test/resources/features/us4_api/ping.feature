@Epic:4-API @US:4_BookingApi
Feature: Booking API - Health check

  GET /ping is the service health check; restful-booker answers 201 Created.

  Background:
    Given the client can call the booking API

  @TC:77 @smoke
  Scenario: The health check reports the service is up
    When the client pings the API
    Then the response status code is 201
    And the response body contains "Created"
