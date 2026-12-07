package com.stepdefinitions.booking_api;

import com.screenplay.core.api.tasks.DeleteABooking;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;

/**
 * DELETE /booking/{id}. Authorization scheme is part of the step, covering the
 * 201 success and the 403 unauthorized case.
 */
public class DeleteBookingStepDefinitions {

    @When("the client deletes the booking authorized by {string}")
    public void theClientDeletesTheBooking(String auth) {
        Actor actor = OnStage.theActorInTheSpotlight();
        actor.attemptsTo(DeleteABooking.withId((int) actor.recall("bookingid"), auth));
    }
}
