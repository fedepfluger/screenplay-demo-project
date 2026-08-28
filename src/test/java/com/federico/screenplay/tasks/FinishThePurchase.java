package com.federico.screenplay.tasks;

import com.federico.screenplay.interactions.JsClick;
import com.federico.screenplay.ui.CheckoutPage;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class FinishThePurchase implements Task {

    public static FinishThePurchase now() {
        return Tasks.instrumented(FinishThePurchase.class);
    }

    @Override
    @Step("{0} confirms the purchase")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                JsClick.on(CheckoutPage.FINISH_BUTTON),
                WaitUntil.the(CheckoutPage.CONFIRMATION_HEADER, isVisible()).forNoMoreThan(10).seconds()
        );
    }
}
