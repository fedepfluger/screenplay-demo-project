package com.screenplay.core.tasks;

import com.screenplay.core.actions.JsClick;
import com.screenplay.core.elements.Element;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class OpenTheCart implements Task {

    public static OpenTheCart now() {
        return Tasks.instrumented(OpenTheCart.class);
    }

    @Override
    @Step("{0} opens the shopping cart")
    public <T extends Actor> void performAs(T actor) {
        Element elements = new Element();

        actor.attemptsTo(
                JsClick.on(elements.getElement("cart link")),
                WaitUntil.the(elements.getElement("checkout button"), isVisible())
                        .forNoMoreThan(10).seconds()
        );
    }
}
