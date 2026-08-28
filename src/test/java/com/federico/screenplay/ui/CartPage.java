package com.federico.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CartPage {

    public static final Target CART_ITEMS = Target.the("cart items")
            .located(By.className("cart_item"));

    public static final Target CHECKOUT_BUTTON = Target.the("Checkout button")
            .located(By.id("checkout"));
}
