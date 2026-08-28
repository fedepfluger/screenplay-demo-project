package com.federico.screenplay.tasks;

import com.federico.screenplay.interactions.JsClick;
import com.federico.screenplay.ui.ProductsPage;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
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
        actor.attemptsTo(
                WaitUntil.the(ProductsPage.addToCartButtonFor(productSlug), isVisible())
                        .forNoMoreThan(10).seconds(),
                JsClick.on(ProductsPage.addToCartButtonFor(productSlug)),
                // The badge is rendered asynchronously once React updates the cart.
                WaitUntil.the(ProductsPage.CART_BADGE, isVisible()).forNoMoreThan(10).seconds()
        );
    }
}
