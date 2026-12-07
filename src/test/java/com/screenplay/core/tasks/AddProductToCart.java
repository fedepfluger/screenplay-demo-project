package com.screenplay.core.tasks;

import com.screenplay.core.actions.JsClick;
import com.screenplay.core.elements.Element;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AddProductToCart implements Task {

    private final String productSlug;

    public AddProductToCart(String productSlug) {
        this.productSlug = productSlug;
    }

    public static AddProductToCart named(String productSlug) {
        return Tasks.instrumented(AddProductToCart.class, productSlug);
    }

    @Override
    @Step("{0} adds '#productSlug' to the cart")
    public <T extends Actor> void performAs(T actor) {
        Element elements = new Element();
        // One quoted value (the slug) selects the dynamic add-to-cart button.
        Target addButton = elements.getElement("add to cart '" + productSlug + "' button");

        actor.attemptsTo(
                WaitUntil.the(addButton, isVisible()).forNoMoreThan(10).seconds(),
                JsClick.on(addButton),
                // The badge is rendered asynchronously once React updates the cart.
                WaitUntil.the(elements.getElement("cart badge"), isVisible()).forNoMoreThan(10).seconds()
        );
    }
}
