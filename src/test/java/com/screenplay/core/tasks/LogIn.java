package com.screenplay.core.tasks;

import com.screenplay.core.abilities.Authenticate;
import com.screenplay.core.elements.Element;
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
        Element elements = new Element();

        actor.attemptsTo(
                Enter.theValue(credentials.username()).into(elements.getElement("username field")),
                Enter.theValue(credentials.password()).into(elements.getElement("password field")),
                Click.on(elements.getElement("login button"))
        );
    }
}
