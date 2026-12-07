package com.screenplay.core.api.tasks;

import com.screenplay.core.api.BookingApi;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.rest.interactions.Post;

/**
 * POSTs a booking body to /booking.
 *
 * The body is sent as a raw JSON string so field types are exactly as written
 * (needed for invalid-type / null / empty cases). The Content-Type is
 * controllable: an empty string sends none, which exercises the header
 * validation (restful-booker answers 500 without it).
 */
public class CreateABooking implements Task {

    /** Sentinel for "send no Content-Type header". */
    public static final String NO_CONTENT_TYPE = "";

    private final String body;
    private final String contentType;
    private final String accept;

    public CreateABooking(String body, String contentType, String accept) {
        this.body = body;
        this.contentType = contentType;
        this.accept = accept;
    }

    public static CreateABooking withBody(String body) {
        return Tasks.instrumented(CreateABooking.class, body, "application/json", "application/json");
    }

    public static CreateABooking withBodyAndContentType(String body, String contentType) {
        return Tasks.instrumented(CreateABooking.class, body, contentType, "application/json");
    }

    @Override
    @Step("{0} creates a booking")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Post.to(BookingApi.BOOKING).with(request -> {
                    if (!contentType.isEmpty()) {
                        request.contentType(contentType);
                    }
                    if (!accept.isEmpty()) {
                        request.accept(accept);
                    }
                    return request.body(body);
                }));
    }
}
