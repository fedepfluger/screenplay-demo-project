package com.federico.screenplay.questions;

import com.federico.screenplay.ui.ProductsPage;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class CurrentPage {

    public static Question<String> title() {
        return Text.of(ProductsPage.PAGE_TITLE);
    }
}
