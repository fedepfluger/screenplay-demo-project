package com.stepdefinitions.booking_api;

import com.screenplay.core.api.Json;
import com.screenplay.core.api.tasks.PatchABooking;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * PATCH /booking/{id} - partial update. A PATCH body is small, so it is built
 * inline from a table (field -> value) rather than a file. Authorization scheme
 * is part of the step, covering the happy path and the 403 case.
 */
public class PartialUpdateBookingStepDefinitions {

    @When("the client partially updates the booking authorized by {string} with:")
    public void theClientPartiallyUpdates(String auth, DataTable fields) {
        Actor actor = OnStage.theActorInTheSpotlight();
        Map<String, Object> body = new LinkedHashMap<>(fields.asMap());
        actor.attemptsTo(PatchABooking.withIdAndBody((int) actor.recall("bookingid"), Json.from(body), auth));
    }
}
