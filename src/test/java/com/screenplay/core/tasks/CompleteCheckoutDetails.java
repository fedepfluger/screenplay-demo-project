package com.screenplay.core.tasks;

import com.config.CheckoutCustomer;
import com.screenplay.core.actions.JsClick;
import com.screenplay.core.actions.JsEnter;
import com.screenplay.core.elements.Element;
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
        Element elements = new Element();

        actor.attemptsTo(
                JsEnter.theValue(CheckoutCustomer.firstName(), elements.getElement("first name field")),
                JsEnter.theValue(CheckoutCustomer.lastName(), elements.getElement("last name field")),
                JsEnter.theValue(CheckoutCustomer.postalCode(), elements.getElement("postal code field")),
                JsClick.on(elements.getElement("continue button")),
                WaitUntil.the(elements.getElement("total label"), isVisible())
                        .forNoMoreThan(10).seconds()
        );
    }
}
