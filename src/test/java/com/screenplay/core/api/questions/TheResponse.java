package com.screenplay.core.api.questions;

import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Question;

/**
 * Reads the last REST response the actor received. Backed by SerenityRest,
 * which records the response per thread after each Screenplay REST interaction.
 */
public class TheResponse {

    public static Question<Integer> statusCode() {
        return actor -> SerenityRest.lastResponse().statusCode();
    }

    public static Question<String> body() {
        return actor -> SerenityRest.lastResponse().asString();
    }

    public static Question<String> field(String jsonPath) {
        return actor -> SerenityRest.lastResponse().jsonPath().getString(jsonPath);
    }
}
