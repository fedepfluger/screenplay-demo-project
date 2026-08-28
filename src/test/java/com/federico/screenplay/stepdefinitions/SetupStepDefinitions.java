package com.federico.screenplay.stepdefinitions;

import io.cucumber.java.Before;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

/**
 * Sets the stage once per scenario.
 *
 * The original training project used a static singleton here, which cached the
 * actor across scenarios and broke under parallel execution. OnlineCast gives
 * each scenario a fresh actor and its own browser.
 */
public class SetupStepDefinitions {

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }
}
