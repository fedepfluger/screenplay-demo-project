package com.stepdefinitions.booking_api;

import com.config.ConfiguredValue;
import com.screenplay.core.api.Json;
import com.screenplay.core.api.JsonResource;
import com.screenplay.core.api.tasks.CreateABooking;
import com.screenplay.core.api.tasks.GetAToken;
import io.cucumber.java.en.Given;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Shared setup for the stateful endpoints (GET-by-id, PUT, PATCH, DELETE):
 * creating a booking to act on (the dataset rotates, so a known id can't be
 * assumed) and obtaining an auth token. Both results are remembered on the
 * actor - the booking id as {@code bookingid}, the token via GetAToken.
 */
public class BookingContextStepDefinitions {

    @Given("a booking exists")
    public void aBookingExists() {
        Actor actor = OnStage.theActorInTheSpotlight();
        actor.attemptsTo(CreateABooking.withBody(JsonResource.requestBody("create_booking", "valid")));
        int id = SerenityRest.lastResponse().jsonPath().getInt("bookingid");
        actor.remember("bookingid", id);
    }

    @Given("the client has a valid token")
    public void theClientHasAValidToken() {
        Map<String, Object> credentials = new LinkedHashMap<>();
        credentials.put("username", credential("username"));
        credentials.put("password", credential("password"));
        OnStage.theActorInTheSpotlight().attemptsTo(GetAToken.withCredentials(Json.from(credentials)));
    }

    private static String credential(String field) {
        return ConfiguredValue.forProperty(
                "api.auth." + field,
                "API_AUTH_" + field.toUpperCase(java.util.Locale.ROOT));
    }
}
