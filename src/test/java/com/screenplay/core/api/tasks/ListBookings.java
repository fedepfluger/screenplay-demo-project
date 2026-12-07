package com.screenplay.core.api.tasks;

import com.screenplay.core.api.BookingApi;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.rest.interactions.Get;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * GETs /booking, optionally filtered by query parameters.
 *
 * The same low-code idea as the request-body steps applies here: a table of
 * param/value pairs builds the query string, so one step covers "all bookings"
 * (no params) and any filter combination (firstname, lastname, checkin,
 * checkout).
 */
public class ListBookings implements Task {

    private final Map<String, String> queryParams;

    public ListBookings(Map<String, String> queryParams) {
        this.queryParams = queryParams;
    }

    public static ListBookings all() {
        return Tasks.instrumented(ListBookings.class, new LinkedHashMap<String, String>());
    }

    public static ListBookings filteredBy(Map<String, String> queryParams) {
        return Tasks.instrumented(ListBookings.class, queryParams);
    }

    @Override
    @Step("{0} lists the bookings")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Get.resource(BookingApi.BOOKING).with(request -> {
                    queryParams.forEach(request::queryParam);
                    return request.accept("application/json");
                }));
    }
}
