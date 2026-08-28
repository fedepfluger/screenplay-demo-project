package com.federico.screenplay.tasks;

import com.federico.screenplay.config.CheckoutCustomer;
import com.federico.screenplay.interactions.JsClick;
import com.federico.screenplay.interactions.JsEnter;
import com.federico.screenplay.ui.CheckoutPage;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/**
 * Fills in the checkout form with the configured customer details.
 *
 * The values are resolved from the environment (or serenity.conf) rather than
 * passed in from the feature file, so no personal data is committed.
 */
public class CompleteCheckoutDetails implements Task {

    public static CompleteCheckoutDetails forTheConfiguredCustomer() {
        return Tasks.instrumented(CompleteCheckoutDetails.class);
    }

    @Override
    @Step("{0} fills in the checkout details for the configured customer")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                JsEnter.theValue(CheckoutCustomer.firstName(), CheckoutPage.FIRST_NAME_FIELD),
                JsEnter.theValue(CheckoutCustomer.lastName(), CheckoutPage.LAST_NAME_FIELD),
                JsEnter.theValue(CheckoutCustomer.postalCode(), CheckoutPage.POSTAL_CODE_FIELD),
                JsClick.on(CheckoutPage.CONTINUE_BUTTON),
                WaitUntil.the(CheckoutPage.TOTAL, isVisible()).forNoMoreThan(10).seconds()
        );
    }
}
