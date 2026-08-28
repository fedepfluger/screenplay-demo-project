package com.federico.screenplay.tasks;

import com.federico.screenplay.abilities.Authenticate;
import com.federico.screenplay.ui.LoginPage;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

/**
 * Submits the login form with only some of the fields filled in, to exercise
 * the required-field validations. "username" or "password" selects which one.
 */
public class SubmitLoginForm implements Task {

    private final String fieldToFill;

    public SubmitLoginForm(String fieldToFill) {
        this.fieldToFill = fieldToFill;
    }

    public static SubmitLoginForm withOnlyThe(String fieldToFill) {
        return Tasks.instrumented(SubmitLoginForm.class, fieldToFill);
    }

    @Override
    @Step("{0} submits the login form with only the #fieldToFill")
    public <T extends Actor> void performAs(T actor) {
        Authenticate credentials = Authenticate.as(actor);

        if ("username".equalsIgnoreCase(fieldToFill)) {
            actor.attemptsTo(Enter.theValue(credentials.username()).into(LoginPage.USERNAME_FIELD));
        } else {
            actor.attemptsTo(Enter.theValue(credentials.password()).into(LoginPage.PASSWORD_FIELD));
        }
        actor.attemptsTo(Click.on(LoginPage.LOGIN_BUTTON));
    }
}
