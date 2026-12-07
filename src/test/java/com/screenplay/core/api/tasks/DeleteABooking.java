package com.screenplay.core.api.tasks;

import com.screenplay.core.api.Authorization;
import com.screenplay.core.api.BookingApi;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.rest.interactions.Delete;

/**
 * DELETEs /booking/{id}. Needs authorization (none/token/invalid token/basic),
 * applied by {@link Authorization}; restful-booker answers 201 on success.
 */
public class DeleteABooking implements Task {

    private final int id;
    private final String auth;

    public DeleteABooking(int id, String auth) {
        this.id = id;
        this.auth = auth;
    }

    public static DeleteABooking withId(int id, String auth) {
        return Tasks.instrumented(DeleteABooking.class, id, auth);
    }

    @Override
    @Step("{0} deletes booking #{0}")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Delete.from(BookingApi.BOOKING_BY_ID).with(request -> {
                    request.pathParam("id", id).contentType("application/json");
                    return Authorization.applyTo(request, actor, auth);
                }));
    }
}
