package com.screenplay.core.questions;

import com.screenplay.core.elements.Element;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class CurrentPage {

    public static Question<String> title() {
        return Text.of(new Element().getElement("page title"));
    }
}
