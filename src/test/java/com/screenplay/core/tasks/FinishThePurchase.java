package com.screenplay.core.tasks;

import com.screenplay.core.actions.JsClick;
import com.screenplay.core.elements.Element;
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
        Element elements = new Element();

        actor.attemptsTo(
                JsClick.on(elements.getElement("finish button")),
                WaitUntil.the(elements.getElement("confirmation label"), isVisible())
                        .forNoMoreThan(10).seconds()
        );
    }
}
