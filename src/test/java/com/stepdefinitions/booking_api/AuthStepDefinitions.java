package com.stepdefinitions.booking_api;

import com.config.ConfiguredValue;
import com.screenplay.core.api.Json;
import com.screenplay.core.api.questions.TheResponse;
import com.screenplay.core.api.tasks.GetAToken;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.datatable.DataTable;
import net.serenitybdd.screenplay.actors.OnStage;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.emptyOrNullString;
import static org.hamcrest.Matchers.not;

/**
 * /auth has only two fields, so the request is built from a table in the
 * feature. Value conventions in the table:
 *   - {@code valid}  resolve the configured value at runtime (api.auth.&lt;field&gt;
 *                    / API_AUTH_&lt;FIELD&gt;) - so no real credential is ever
 *                    written in a feature file or hardcoded in the project
 *   - {@code empty}  an empty string
 *   - {@code null}   a JSON null
 *   - a missing row  omits the field entirely (missing-mandatory cases)
 *   - anything else  a literal value (e.g. a deliberately wrong password)
 */
public class AuthStepDefinitions {

    @When("the client requests a token with:")
    public void theClientRequestsATokenWith(DataTable credentials) {
        Map<String, Object> body = new LinkedHashMap<>();
        credentials.asMap().forEach((field, value) -> body.put(field, resolve(field, value)));

        OnStage.theActorInTheSpotlight().attemptsTo(GetAToken.withCredentials(Json.from(body)));
    }

    @Then("an authentication token is returned")
    public void anAuthenticationTokenIsReturned() {
        OnStage.theActorInTheSpotlight().should(
                seeThat("the token", TheResponse.field("token"), not(emptyOrNullString())));
    }

    private Object resolve(String field, String value) {
        if ("null".equalsIgnoreCase(value)) {
            return null;
        }
        if ("empty".equalsIgnoreCase(value)) {
            return "";
        }
        if ("valid".equalsIgnoreCase(value)) {
            return ConfiguredValue.forProperty(
                    "api.auth." + field,
                    "API_AUTH_" + field.toUpperCase(Locale.ROOT));
        }
        return value;
    }
}
