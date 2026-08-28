package com.federico.screenplay.questions;

import com.federico.screenplay.ui.CheckoutPage;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class TheOrder {

    public static Question<String> itemTotal() {
        return Text.of(CheckoutPage.ITEM_TOTAL);
    }

    public static Question<String> tax() {
        return Text.of(CheckoutPage.TAX);
    }

    public static Question<String> total() {
        return Text.of(CheckoutPage.TOTAL);
    }

    public static Question<String> confirmationHeader() {
        return Text.of(CheckoutPage.CONFIRMATION_HEADER);
    }
}
