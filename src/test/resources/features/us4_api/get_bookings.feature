@Epic:4-API @US:4_BookingApi
Feature: Booking API - List bookings

  GET /booking returns the booking ids, optionally narrowed by query filters.
  Filters are built from a table the same low-code way request bodies are: "*"
  skips a filter, so one Scenario Outline can add filters one at a time.

  Background:
    Given the client can call the booking API

  @TC:60 @smoke
  Scenario: Listing every booking returns the id collection
    When the client lists all bookings
    Then the response status code is 200
    And the response satisfies the "get_bookings" contract

  @TC:61
  Scenario Outline: Filtering the list still returns the id collection
    When the client lists bookings filtered by:
      | firstname   | lastname   |
      | <firstname> | <lastname> |
    Then the response status code is 200
    And the response satisfies the "get_bookings" contract

    Examples:
      | firstname | lastname |
      | Jim       | *        |
      | *         | Brown    |
      | Jim       | Brown    |

  @TC:62
  Scenario: An unknown filter is ignored, not rejected
    When the client lists bookings filtered by:
      | nonexistent |
      | whatever    |
    Then the response status code is 200
    And the response satisfies the "get_bookings" contract
