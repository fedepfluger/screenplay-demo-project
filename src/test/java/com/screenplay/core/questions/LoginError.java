package com.screenplay.core.questions;

import com.screenplay.core.elements.Element;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class LoginError {

    public static Question<String> message() {
        return Text.of(new Element().getElement("error label"));
    }
}
