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
 * Logs in using whatever credentials the actor carries in their Authenticate
 * ability. The task never sees a literal username or password.
 */
public class LogIn implements Task {

    public static LogIn withTheirCredentials() {
        return Tasks.instrumented(LogIn.class);
    }

    @Override
    @Step("{0} logs in with their credentials")
    public <T extends Actor> void performAs(T actor) {
        Authenticate credentials = Authenticate.as(actor);

        actor.attemptsTo(
                Enter.theValue(credentials.username()).into(LoginPage.USERNAME_FIELD),
                Enter.theValue(credentials.password()).into(LoginPage.PASSWORD_FIELD),
                Click.on(LoginPage.LOGIN_BUTTON)
        );
    }
}
