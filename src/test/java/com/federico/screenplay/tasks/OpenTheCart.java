package com.federico.screenplay.tasks;

import com.federico.screenplay.interactions.JsClick;
import com.federico.screenplay.ui.CartPage;
import com.federico.screenplay.ui.ProductsPage;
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
        actor.attemptsTo(
                JsClick.on(ProductsPage.CART_LINK),
                WaitUntil.the(CartPage.CHECKOUT_BUTTON, isVisible()).forNoMoreThan(10).seconds()
        );
    }
}
