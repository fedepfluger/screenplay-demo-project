package com.stepdefinitions.login;

import com.screenplay.core.abilities.Authenticate;
import com.screenplay.core.questions.LoginError;
import com.screenplay.core.tasks.LogIn;
import com.screenplay.core.tasks.NavigateTo;
import com.screenplay.core.tasks.SubmitLoginForm;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class LoginStepDefinitions {

    @Given("the user has the ability to log in as {string}")
    public void theUserHasTheAbilityToLogInAs(String userProfile) {
        OnStage.theActorCalled("the user").can(Authenticate.asA(userProfile));
    }

    @Given("the user is on the {string} page")
    public void theUserIsOnTheLoginPage(String page) {
        OnStage.theActorInTheSpotlight().attemptsTo(NavigateTo.thePage(page));
    }

    @When("the user returns to the {string} page")
    public void theUserReturnsToTheLoginPage(String page) {
        OnStage.theActorInTheSpotlight().attemptsTo(NavigateTo.thePage(page));
    }

    @When("the user logs in with their credentials")
    public void theUserLogsInWithTheirCredentials() {
        OnStage.theActorInTheSpotlight().attemptsTo(LogIn.withTheirCredentials());
    }

    @When("the user submits the login form with only the {string}")
    public void theUserSubmitsTheLoginFormWithOnlyThe(String field) {
        OnStage.theActorInTheSpotlight().attemptsTo(SubmitLoginForm.withOnlyThe(field));
    }

    @Then("the user sees the login error {string}")
    public void theUserSeesTheLoginError(String expectedError) {
        OnStage.theActorInTheSpotlight().should(
                seeThat("the login error", LoginError.message(), equalTo(expectedError)));
    }
}
