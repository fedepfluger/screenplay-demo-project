package com.screenplay.core.questions;

import com.screenplay.core.elements.Element;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class TheOrder {

    public static Question<String> itemTotal() {
        return Text.of(new Element().getElement("item total label"));
    }

    public static Question<String> tax() {
        return Text.of(new Element().getElement("tax label"));
    }

    public static Question<String> total() {
        return Text.of(new Element().getElement("total label"));
    }

    public static Question<String> confirmationHeader() {
        return Text.of(new Element().getElement("confirmation label"));
    }
}
