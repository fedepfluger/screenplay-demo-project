package com.screenplay.core.api.tasks;

import com.screenplay.core.api.BookingApi;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.rest.interactions.Get;

/**
 * GETs /ping, the health-check endpoint (restful-booker answers 201).
 */
public class Ping implements Task {

    public static Ping theApi() {
        return Tasks.instrumented(Ping.class);
    }

    @Override
    @Step("{0} pings the API")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Get.resource(BookingApi.PING));
    }
}
