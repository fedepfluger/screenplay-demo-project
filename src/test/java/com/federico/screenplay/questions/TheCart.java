package com.federico.screenplay.questions;

import com.federico.screenplay.ui.CartPage;
import com.federico.screenplay.ui.ProductsPage;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class TheCart {

    /** Number shown on the cart badge, or 0 when the badge is not displayed. */
    public static Question<Integer> itemCount() {
        return actor -> {
            var badges = ProductsPage.CART_BADGE.resolveAllFor(actor);
            return badges.isEmpty() ? 0 : Integer.parseInt(badges.get(0).getText().trim());
        };
    }

    public static Question<Integer> lineItemCount() {
        return actor -> CartPage.CART_ITEMS.resolveAllFor(actor).size();
    }

    public static Question<String> priceOf(String productName) {
        return Text.of(ProductsPage.priceOf(productName));
    }
}
