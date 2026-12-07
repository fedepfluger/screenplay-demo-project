package com.screenplay.core.questions;

import com.screenplay.core.elements.Element;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class TheCart {

    /** Number shown on the cart badge, or 0 when the badge is not displayed. */
    public static Question<Integer> itemCount() {
        return actor -> {
            var badges = new Element().getElement("cart badge").resolveAllFor(actor);
            return badges.isEmpty() ? 0 : Integer.parseInt(badges.get(0).getText().trim());
        };
    }

    public static Question<Integer> lineItemCount() {
        return actor -> new Element().getElement("cart item").resolveAllFor(actor).size();
    }

    public static Question<String> priceOf(String productName) {
        // One quoted value (the product name) selects the dynamic price label.
        return Text.of(new Element().getElement("price '" + productName + "' label"));
    }
}
