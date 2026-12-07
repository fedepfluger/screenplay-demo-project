package com.stepdefinitions.booking_api;

import com.screenplay.core.api.tasks.Ping;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;

/**
 * GET /ping - the health check.
 */
public class PingStepDefinitions {

    @When("the client pings the API")
    public void theClientPingsTheApi() {
        OnStage.theActorInTheSpotlight().attemptsTo(Ping.theApi());
    }
}
