package com.stepdefinitions.global;

import com.screenplay.core.actions.MoveOver;
import com.screenplay.core.elements.Element;
import com.screenplay.core.questions.CurrentPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

/**
 * Steps reused across more than one feature.
 *
 * Keeping a step here (instead of in a feature-specific class) is deliberate:
 * it is phrased the same in several feature files, so it must be defined
 * exactly once. "the user reaches the products page titled ..." is shared by
 * US1_Login (TC:1) and US2_Purchase (TC:10).
 */
public class CommonStepDefinitions {

    @Then("the user reaches the products page titled {string}")
    public void theUserReachesTheProductsPageTitled(String expectedTitle) {
        OnStage.theActorInTheSpotlight().should(
                seeThat("the page title", CurrentPage.title(), equalTo(expectedTitle)));
    }

    @When("move over to {string}")
    public void moveOverTo(String element) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                MoveOver.to(new Element().getElement(element)));
    }
}
