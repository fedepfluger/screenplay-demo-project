package com.screenplay.core.api;

/**
 * Endpoint paths of the restful-booker API. The base URL is not here - it is
 * resolved per environment from serenity.conf (`api.base.url` / API_BASE_URL)
 * and given to the actor's CallAnApi ability.
 */
public final class BookingApi {

    private BookingApi() {
    }

    public static final String AUTH = "/auth";
    public static final String BOOKING = "/booking";
    public static final String BOOKING_BY_ID = "/booking/{id}";
    public static final String PING = "/ping";
}
