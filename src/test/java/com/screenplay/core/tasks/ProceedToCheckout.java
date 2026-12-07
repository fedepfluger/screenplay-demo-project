package com.screenplay.core.tasks;

import com.screenplay.core.actions.JsClick;
import com.screenplay.core.elements.Element;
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
        Element elements = new Element();

        actor.attemptsTo(
                JsClick.on(elements.getElement("checkout button")),
                WaitUntil.the(elements.getElement("first name field"), isVisible())
                        .forNoMoreThan(10).seconds()
        );
    }
}
