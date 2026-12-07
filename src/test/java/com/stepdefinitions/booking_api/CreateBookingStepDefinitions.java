package com.stepdefinitions.booking_api;

import com.screenplay.core.api.BodyOverrides;
import com.screenplay.core.api.JsonResource;
import com.screenplay.core.api.tasks.CreateABooking;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;

import java.util.Map;

/**
 * /booking has many fields and a nested object, so request bodies come from
 * resources/api/requests/create_booking/<variant>.json instead of a table.
 */
public class CreateBookingStepDefinitions {

    private static final String ENDPOINT = "create_booking";

    @When("the client creates a booking from the {string} request")
    public void theClientCreatesABookingFrom(String variant) {
        String body = JsonResource.requestBody(ENDPOINT, variant);
        OnStage.theActorInTheSpotlight().attemptsTo(CreateABooking.withBody(body));
    }

    @When("the client creates a booking from the {string} request with the {string} Content-Type")
    public void theClientCreatesABookingWithContentType(String variant, String contentType) {
        String body = JsonResource.requestBody(ENDPOINT, variant);
        OnStage.theActorInTheSpotlight().attemptsTo(
                CreateABooking.withBodyAndContentType(body, contentType));
    }

    /**
     * Starts from a base request file and overrides individual fields from the
     * table (one row, columns = field names). Use {@code *} to keep a field,
     * {@code empty}/{@code null} for those values - so one Scenario Outline can
     * change a single field at a time.
     */
    @When("the client creates a booking from the {string} request overriding:")
    public void theClientCreatesABookingOverriding(String variant, DataTable overrides) {
        String base = JsonResource.requestBody(ENDPOINT, variant);
        Map<String, String> row = overrides.asMaps().get(0);
        OnStage.theActorInTheSpotlight().attemptsTo(
                CreateABooking.withBody(BodyOverrides.apply(base, row)));
    }

    /**
     * Starts from a base request file and adds/sets fields at a dot-path (table
     * columns = paths, e.g. {@code bookingdates.checkin}). Use {@code *} to skip
     * a path - so one Scenario Outline can add a single field at a time.
     */
    @When("the client creates a booking from the {string} request adding:")
    public void theClientCreatesABookingAdding(String variant, DataTable pathValues) {
        String base = JsonResource.requestBody(ENDPOINT, variant);
        Map<String, String> row = pathValues.asMaps().get(0);
        OnStage.theActorInTheSpotlight().attemptsTo(
                CreateABooking.withBody(BodyOverrides.add(base, row)));
    }

    /**
     * Starts from a base request file and removes the fields marked in the table
     * (one row, columns = field names). Use {@code *} to keep a field - so one
     * Scenario Outline can drop a single field at a time (missing-field cases).
     */
    @When("the client creates a booking from the {string} request removing:")
    public void theClientCreatesABookingRemoving(String variant, DataTable fields) {
        String base = JsonResource.requestBody(ENDPOINT, variant);
        Map<String, String> row = fields.asMaps().get(0);
        OnStage.theActorInTheSpotlight().attemptsTo(
                CreateABooking.withBody(BodyOverrides.removing(base, row)));
    }
}
