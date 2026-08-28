package com.federico.screenplay.questions;

import com.federico.screenplay.ui.LoginPage;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class LoginError {

    public static Question<String> message() {
        return Text.of(LoginPage.ERROR_MESSAGE);
    }
}
