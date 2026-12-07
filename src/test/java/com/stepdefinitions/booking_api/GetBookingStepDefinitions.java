package com.stepdefinitions.booking_api;

import com.screenplay.core.api.tasks.GetABooking;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;

/**
 * GET /booking/{id} - a single booking. Uses the booking id remembered by the
 * "a booking exists" setup step; the not-found case uses an id that cannot exist.
 */
public class GetBookingStepDefinitions {

    private static final int UNKNOWN_ID = 99999999;

    @When("the client gets the existing booking")
    public void theClientGetsTheExistingBooking() {
        Actor actor = OnStage.theActorInTheSpotlight();
        actor.attemptsTo(GetABooking.withId((int) actor.recall("bookingid")));
    }

    @When("the client gets the existing booking accepting {string}")
    public void theClientGetsTheExistingBookingAccepting(String accept) {
        Actor actor = OnStage.theActorInTheSpotlight();
        actor.attemptsTo(GetABooking.withIdAccepting((int) actor.recall("bookingid"), accept));
    }

    @When("the client gets a booking that does not exist")
    public void theClientGetsABookingThatDoesNotExist() {
        OnStage.theActorInTheSpotlight().attemptsTo(GetABooking.withId(UNKNOWN_ID));
    }
}
