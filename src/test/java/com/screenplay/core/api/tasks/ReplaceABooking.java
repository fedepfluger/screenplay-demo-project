package com.screenplay.core.api.tasks;

import com.screenplay.core.api.Authorization;
import com.screenplay.core.api.BookingApi;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.rest.interactions.Put;

/**
 * PUTs a full booking body to /booking/{id}. The write endpoints need
 * authorization, so the scheme (none/token/invalid token/basic) is passed in
 * and applied by {@link Authorization}.
 */
public class ReplaceABooking implements Task {

    private final int id;
    private final String body;
    private final String auth;

    public ReplaceABooking(int id, String body, String auth) {
        this.id = id;
        this.body = body;
        this.auth = auth;
    }

    public static ReplaceABooking withIdAndBody(int id, String body, String auth) {
        return Tasks.instrumented(ReplaceABooking.class, id, body, auth);
    }

    @Override
    @Step("{0} replaces booking #{0}")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Put.to(BookingApi.BOOKING_BY_ID).with(request -> {
                    request.pathParam("id", id).contentType("application/json").accept("application/json");
                    Authorization.applyTo(request, actor, auth);
                    return request.body(body);
                }));
    }
}
