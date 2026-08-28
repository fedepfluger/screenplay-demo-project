package com.federico.screenplay.stepdefinitions;

import com.federico.screenplay.abilities.Authenticate;
import com.federico.screenplay.questions.CurrentPage;
import com.federico.screenplay.questions.LoginError;
import com.federico.screenplay.tasks.LogIn;
import com.federico.screenplay.tasks.NavigateTo;
import com.federico.screenplay.tasks.SubmitLoginForm;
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

    @Given("the user is on the login page")
    public void theUserIsOnTheLoginPage() {
        OnStage.theActorInTheSpotlight().attemptsTo(NavigateTo.thePage("login"));
    }

    @When("the user returns to the login page")
    public void theUserReturnsToTheLoginPage() {
        OnStage.theActorInTheSpotlight().attemptsTo(NavigateTo.thePage("login"));
    }

    @When("the user logs in with their credentials")
    public void theUserLogsInWithTheirCredentials() {
        OnStage.theActorInTheSpotlight().attemptsTo(LogIn.withTheirCredentials());
    }

    @When("the user submits the login form with only the {string}")
    public void theUserSubmitsTheLoginFormWithOnlyThe(String field) {
        OnStage.theActorInTheSpotlight().attemptsTo(SubmitLoginForm.withOnlyThe(field));
    }

    @Then("the user reaches the products page titled {string}")
    public void theUserReachesTheProductsPageTitled(String expectedTitle) {
        OnStage.theActorInTheSpotlight().should(
                seeThat("the page title", CurrentPage.title(), equalTo(expectedTitle)));
    }

    @Then("the user sees the login error {string}")
    public void theUserSeesTheLoginError(String expectedError) {
        OnStage.theActorInTheSpotlight().should(
                seeThat("the login error", LoginError.message(), equalTo(expectedError)));
    }
}
