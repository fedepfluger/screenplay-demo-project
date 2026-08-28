package com.federico.screenplay.stepdefinitions;

import com.federico.screenplay.abilities.Authenticate;
import com.federico.screenplay.questions.TheCart;
import com.federico.screenplay.questions.TheOrder;
import com.federico.screenplay.tasks.*;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class PurchaseStepDefinitions {

    @Given("a {string} user is logged in to the site")
    public void aUserIsLoggedInToTheSite(String userProfile) {
        OnStage.theActorCalled("the user")
                .whoCan(Authenticate.asA(userProfile))
                .attemptsTo(
                        NavigateTo.thePage("login"),
                        LogIn.withTheirCredentials()
                );
    }

    @When("the user adds {string} to the cart")
    public void theUserAddsToTheCart(String productSlug) {
        OnStage.theActorInTheSpotlight().attemptsTo(AddProductToCart.named(productSlug));
    }

    @Then("the cart shows {int} items")
    public void theCartShowsItems(int expectedCount) {
        OnStage.theActorInTheSpotlight().should(
                seeThat("the cart item count", TheCart.itemCount(), equalTo(expectedCount)));
    }

    @Then("the price of {string} is {string}")
    public void thePriceOfIs(String productName, String expectedPrice) {
        OnStage.theActorInTheSpotlight().should(
                seeThat("the product price", TheCart.priceOf(productName), equalTo(expectedPrice)));
    }

    @When("the user opens the cart")
    public void theUserOpensTheCart() {
        OnStage.theActorInTheSpotlight().attemptsTo(OpenTheCart.now());
    }

    @When("the user proceeds to checkout")
    public void theUserProceedsToCheckout() {
        OnStage.theActorInTheSpotlight().attemptsTo(ProceedToCheckout.now());
    }

    @Then("the cart contains {int} line items")
    public void theCartContainsLineItems(int expectedCount) {
        OnStage.theActorInTheSpotlight().should(
                seeThat("the cart line items", TheCart.lineItemCount(), equalTo(expectedCount)));
    }

    @When("the user completes the checkout details")
    public void theUserCompletesTheCheckoutDetails() {
        // Customer details come from the environment / serenity.conf, never
        // from the feature file - see config.CheckoutCustomer.
        OnStage.theActorInTheSpotlight()
                .attemptsTo(CompleteCheckoutDetails.forTheConfiguredCustomer());
    }

    @Then("the order summary shows an item total of {string}")
    public void theOrderSummaryShowsAnItemTotalOf(String expected) {
        OnStage.theActorInTheSpotlight().should(
                seeThat("the item total", TheOrder.itemTotal(), equalTo(expected)));
    }

    @Then("the order summary shows a tax of {string}")
    public void theOrderSummaryShowsATaxOf(String expected) {
        OnStage.theActorInTheSpotlight().should(
                seeThat("the tax", TheOrder.tax(), equalTo(expected)));
    }

    @Then("the order summary shows a total of {string}")
    public void theOrderSummaryShowsATotalOf(String expected) {
        OnStage.theActorInTheSpotlight().should(
                seeThat("the order total", TheOrder.total(), equalTo(expected)));
    }

    @When("the user confirms the purchase")
    public void theUserConfirmsThePurchase() {
        OnStage.theActorInTheSpotlight().attemptsTo(FinishThePurchase.now());
    }

    @Then("the user sees the confirmation {string}")
    public void theUserSeesTheConfirmation(String expected) {
        OnStage.theActorInTheSpotlight().should(
                seeThat("the confirmation header", TheOrder.confirmationHeader(), equalTo(expected)));
    }
}
