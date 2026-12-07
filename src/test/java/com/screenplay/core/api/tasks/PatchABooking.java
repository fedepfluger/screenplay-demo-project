package com.screenplay.core.api.tasks;

import com.screenplay.core.api.Authorization;
import com.screenplay.core.api.BookingApi;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.rest.interactions.Patch;

/**
 * PATCHes a partial booking body to /booking/{id}. Like PUT it needs
 * authorization (none/token/invalid token/basic), applied by {@link Authorization}.
 */
public class PatchABooking implements Task {

    private final int id;
    private final String body;
    private final String auth;

    public PatchABooking(int id, String body, String auth) {
        this.id = id;
        this.body = body;
        this.auth = auth;
    }

    public static PatchABooking withIdAndBody(int id, String body, String auth) {
        return Tasks.instrumented(PatchABooking.class, id, body, auth);
    }

    @Override
    @Step("{0} partially updates booking #{0}")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Patch.to(BookingApi.BOOKING_BY_ID).with(request -> {
                    request.pathParam("id", id).contentType("application/json").accept("application/json");
                    Authorization.applyTo(request, actor, auth);
                    return request.body(body);
                }));
    }
}
