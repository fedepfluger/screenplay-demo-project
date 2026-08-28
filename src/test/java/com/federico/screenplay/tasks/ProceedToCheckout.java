package com.federico.screenplay.tasks;

import com.federico.screenplay.interactions.JsClick;
import com.federico.screenplay.ui.CartPage;
import com.federico.screenplay.ui.CheckoutPage;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ProceedToCheckout implements Task {

    public static ProceedToCheckout now() {
        return Tasks.instrumented(ProceedToCheckout.class);
    }

    @Override
    @Step("{0} proceeds to checkout")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                JsClick.on(CartPage.CHECKOUT_BUTTON),
                WaitUntil.the(CheckoutPage.FIRST_NAME_FIELD, isVisible()).forNoMoreThan(10).seconds()
        );
    }
}
