package com.stepdefinitions.booking_api;

import com.screenplay.core.api.BodyOverrides;
import com.screenplay.core.api.JsonResource;
import com.screenplay.core.api.tasks.ReplaceABooking;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;

import java.util.Map;

/**
 * PUT /booking/{id} - full replacement. The body reuses the create_booking
 * request files; the authorization scheme (none/token/invalid token/basic) is
 * part of the step so a single step covers the happy path and the 403 cases.
 */
public class UpdateBookingStepDefinitions {

    private static final String ENDPOINT = "create_booking";

    @When("the client replaces the booking from the {string} request authorized by {string}")
    public void theClientReplacesTheBooking(String variant, String auth) {
        Actor actor = OnStage.theActorInTheSpotlight();
        String body = JsonResource.requestBody(ENDPOINT, variant);
        actor.attemptsTo(ReplaceABooking.withIdAndBody((int) actor.recall("bookingid"), body, auth));
    }

    @When("the client replaces the booking from the {string} request removing {string} authorized by {string}")
    public void theClientReplacesTheBookingRemoving(String variant, String field, String auth) {
        Actor actor = OnStage.theActorInTheSpotlight();
        String body = BodyOverrides.removing(JsonResource.requestBody(ENDPOINT, variant), Map.of(field, "remove"));
        actor.attemptsTo(ReplaceABooking.withIdAndBody((int) actor.recall("bookingid"), body, auth));
    }
}
