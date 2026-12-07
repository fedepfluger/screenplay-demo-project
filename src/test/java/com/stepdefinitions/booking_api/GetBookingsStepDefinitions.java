package com.stepdefinitions.booking_api;

import com.screenplay.core.api.BodyOverrides;
import com.screenplay.core.api.tasks.ListBookings;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * GET /booking - the list endpoint. Filters are the GET counterpart of the
 * add-field-by-path step: a table of param/value pairs builds the query string,
 * and {@code *} skips a param so one Scenario Outline can add filters one at a
 * time.
 */
public class GetBookingsStepDefinitions {

    @When("the client lists all bookings")
    public void theClientListsAllBookings() {
        OnStage.theActorInTheSpotlight().attemptsTo(ListBookings.all());
    }

    @When("the client lists bookings filtered by:")
    public void theClientListsBookingsFilteredBy(DataTable filters) {
        Map<String, String> row = filters.asMaps().get(0);
        Map<String, String> params = new LinkedHashMap<>();
        row.forEach((param, value) -> {
            if (!BodyOverrides.WILDCARD.equals(value)) {
                params.put(param, value);
            }
        });
        OnStage.theActorInTheSpotlight().attemptsTo(ListBookings.filteredBy(params));
    }
}
