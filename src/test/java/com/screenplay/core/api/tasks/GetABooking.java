package com.screenplay.core.api.tasks;

import com.screenplay.core.api.BookingApi;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.rest.interactions.Get;

/**
 * GETs /booking/{id}. The Accept header is controllable so the same task
 * exercises the JSON (default) and XML representations.
 */
public class GetABooking implements Task {

    private final int id;
    private final String accept;

    public GetABooking(int id, String accept) {
        this.id = id;
        this.accept = accept;
    }

    public static GetABooking withId(int id) {
        return Tasks.instrumented(GetABooking.class, id, "application/json");
    }

    public static GetABooking withIdAccepting(int id, String accept) {
        return Tasks.instrumented(GetABooking.class, id, accept);
    }

    @Override
    @Step("{0} gets booking #{0}")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Get.resource(BookingApi.BOOKING_BY_ID)
                        .with(request -> request.pathParam("id", id).accept(accept)));
    }
}
