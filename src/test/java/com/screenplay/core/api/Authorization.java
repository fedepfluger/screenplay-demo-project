package com.screenplay.core.api;

import com.config.ConfiguredValue;
import io.restassured.specification.RequestSpecification;
import net.serenitybdd.screenplay.Actor;

import java.util.Locale;

/**
 * Applies an authorization scheme to a REST request. restful-booker accepts
 * either a {@code token} cookie (from POST /auth) or HTTP Basic auth for the
 * write endpoints (PUT/PATCH/DELETE).
 *
 * Modes (as written in a feature file):
 *   - {@code none}           send no credentials      (expect 403)
 *   - {@code token}          the token the actor got from GetAToken
 *   - {@code invalid token}  a bogus token            (expect 403)
 *   - {@code basic}          HTTP Basic, credentials resolved from config
 *
 * Credentials are never hardcoded: {@code basic} resolves them the same way
 * {@code valid} does in the auth table (api.auth.&lt;field&gt; / API_AUTH_&lt;FIELD&gt;).
 */
public final class Authorization {

    public static final String TOKEN_KEY = "token";

    private Authorization() {
    }

    public static RequestSpecification applyTo(RequestSpecification request, Actor actor, String mode) {
        switch (mode) {
            case "token":
                return request.cookie(TOKEN_KEY, (String) actor.recall(TOKEN_KEY));
            case "invalid token":
                return request.cookie(TOKEN_KEY, "clearly-not-a-valid-token");
            case "basic":
                return request.auth().preemptive().basic(credential("username"), credential("password"));
            case "none":
            default:
                return request;
        }
    }

    private static String credential(String field) {
        return ConfiguredValue.forProperty(
                "api.auth." + field,
                "API_AUTH_" + field.toUpperCase(Locale.ROOT));
    }
}
