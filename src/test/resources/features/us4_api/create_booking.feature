@Epic:4-API @US:4_BookingApi
Feature: Booking API - Create booking

  POST /booking has many fields and a nested object, so request bodies come from
  resources/api/requests/create_booking/<variant>.json and the expected content
  from resources/api/responses/create_booking/<variant>.json.

  To avoid one file per variation, scenarios can start from a base file and
  override fields inline: "*" keeps a field, "empty"/"null" set those values.

  Background:
    Given the client can call the booking API

  @TC:50 @smoke
  Scenario: Create a booking with every field
    When the client creates a booking from the "valid" request
    Then the response status code is 200
    And the response satisfies the "create_booking" contract

  @TC:51
  Scenario: Create a booking without the optional field
    When the client creates a booking from the "without_optional" request
    Then the response status code is 200
    And the response satisfies the "create_booking" contract

  @TC:52
  Scenario Outline: Emptying a field is still accepted
    When the client creates a booking from the "valid" request overriding:
      | firstname   | lastname   | totalprice   | depositpaid   | checkin   | checkout   | additionalneeds   |
      | <firstname> | <lastname> | <totalprice> | <depositpaid> | <checkin> | <checkout> | <additionalneeds> |
    Then the response status code is 200

    Examples:
      | firstname | lastname | totalprice | depositpaid | checkin | checkout | additionalneeds |
      | empty     | *        | *          | *           | *       | *        | *               |
      | *         | empty    | *          | *           | *       | *        | *               |
      | *         | *        | empty      | *           | *       | *        | *               |
      | *         | *        | *          | empty       | *       | *        | *               |
      | *         | *        | *          | *           | empty   | *        | *               |
      | *         | *        | *          | *           | *       | empty    | *               |
      | *         | *        | *          | *           | *       | *        | empty           |
      | empty     | empty    | empty      | empty       | empty   | empty    | empty           |

  @TC:53
  Scenario: Emptying every field at once is still accepted
    When the client creates a booking from the "valid" request overriding:
      | firstname | lastname | totalprice | depositpaid | checkin | checkout | additionalneeds |
      | empty     | empty    | empty      | empty       | empty   | empty    | empty           |
    Then the response status code is 200

  @TC:54
  Scenario: Unknown extra fields are ignored
    When the client creates a booking from the "extra_field" request
    Then the response status code is 200
    And the response satisfies the "create_booking" contract

  @TC:55
  Scenario Outline: Removing any mandatory field is rejected
    When the client creates a booking from the "valid" request removing:
      | firstname   | lastname   | totalprice   | depositpaid   | bookingdates   |
      | <firstname> | <lastname> | <totalprice> | <depositpaid> | <bookingdates> |
    Then the response status code is 500
    And the response body contains "Internal Server Error"

    Examples:
      | firstname | lastname | totalprice | depositpaid | bookingdates |
      | remove    | *        | *          | *           | *            |
      | *         | remove   | *          | *           | *            |
      | *         | *        | remove     | *           | *            |
      | *         | *        | *          | remove      | *            |
      | *         | *        | *          | *           | remove       |
      | remove    | remove   | remove     | remove      | remove       |

  @TC:56
  Scenario: Removing only the optional field is still accepted
    When the client creates a booking from the "valid" request removing:
      | additionalneeds |
      | remove          |
    Then the response status code is 200
    And the response satisfies the "create_booking" contract

  @TC:57
  Scenario Outline: Null is rejected, an invalid type is coerced
    When the client creates a booking from the "valid" request overriding:
      | firstname   | totalprice   |
      | <firstname> | <totalprice> |
    Then the response status code is <status>
    And the response body contains "<body>"

    Examples:
      | firstname | totalprice   | status | body                  |
      | null      | *            | 500    | Internal Server Error |
      | *         | not-a-number | 200    | bookingid             |

  @TC:59
  Scenario Outline: Adding a field by path (nested paths create the object)
    When the client creates a booking from the "without_optional" request adding:
      | additionalneeds   | bookingdates.checkin   |
      | <additionalneeds> | <checkin>              |
    Then the response status code is 200
    And the response satisfies the "create_booking" contract

    Examples:
      | additionalneeds | checkin    |
      | Breakfast       | *          |
      | *               | 2024-01-01 |
      | Dinner          | 2024-02-02 |

  @TC:58
  Scenario: A request with a non-JSON Content-Type is rejected
    When the client creates a booking from the "valid" request with the "text/plain" Content-Type
    Then the response status code is 500
    And the response body contains "Internal Server Error"
