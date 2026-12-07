package com.stepdefinitions.global;

import com.config.ConfiguredValue;
import com.screenplay.core.api.questions.TheResponse;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;

/**
 * Reusable steps for any REST feature: giving the actor the ability to call the
 * API, and asserting on the last response. Endpoint-specific request steps live
 * in the per-endpoint step classes.
 */
public class ApiStepDefinitions {

    @Given("the client can call the booking API")
    public void theClientCanCallTheBookingApi() {
        String baseUrl = ConfiguredValue.forProperty("api.base.url", "API_BASE_URL");
        OnStage.theActorCalled("the client").whoCan(CallAnApi.at(baseUrl));
    }

    @Then("the response status code is {int}")
    public void theResponseStatusCodeIs(int expected) {
        OnStage.theActorInTheSpotlight().should(
                seeThat("the response status code", TheResponse.statusCode(), equalTo(expected)));
    }

    @Then("the response body contains {string}")
    public void theResponseBodyContains(String text) {
        OnStage.theActorInTheSpotlight().should(
                seeThat("the response body", TheResponse.body(), containsString(text)));
    }

    @Then("the response field {string} equals {string}")
    public void theResponseFieldEquals(String jsonPath, String expected) {
        OnStage.theActorInTheSpotlight().should(
                seeThat("the response field '" + jsonPath + "'", TheResponse.field(jsonPath), equalTo(expected)));
    }

    /**
     * Contract (not content) check: validates the response against the JSON
     * Schema at resources/api/schemas/&lt;endpoint&gt;/response.schema.json. The
     * schema states which fields are mandatory (required) and which are optional,
     * and nested objects can live in their own $ref'd sub-schema files.
     */
    @Then("the response satisfies the {string} contract")
    public void theResponseSatisfiesTheContract(String endpoint) {
        String schema = "api/schemas/" + endpoint + "/response.schema.json";
        assertThat(SerenityRest.lastResponse().asString(), matchesJsonSchemaInClasspath(schema));
    }
}
