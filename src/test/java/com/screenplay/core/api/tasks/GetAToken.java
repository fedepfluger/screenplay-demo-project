package com.screenplay.core.api.tasks;

import com.screenplay.core.api.BookingApi;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.rest.interactions.Post;

/**
 * POSTs credentials to /auth. On success the returned token is remembered on
 * the actor as "token", so later tasks (PUT/PATCH/DELETE) can authenticate.
 */
public class GetAToken implements Task {

    private final String credentialsJson;

    public GetAToken(String credentialsJson) {
        this.credentialsJson = credentialsJson;
    }

    public static GetAToken withCredentials(String credentialsJson) {
        return Tasks.instrumented(GetAToken.class, credentialsJson);
    }

    @Override
    @Step("{0} requests an authentication token")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Post.to(BookingApi.AUTH).with(request -> request
                        .contentType("application/json")
                        .accept("application/json")
                        .body(credentialsJson)));

        String token = SerenityRest.lastResponse().jsonPath().getString("token");
        if (token != null && !token.isBlank()) {
            actor.remember("token", token);
        }
    }
}
