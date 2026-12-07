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
        Element elements = new Element();

        // The field to fill comes from the feature ("username" / "password");
        // it names both the value to enter and the element to enter it into.
        String value = "username".equalsIgnoreCase(fieldToFill)
                ? credentials.username()
                : credentials.password();

        actor.attemptsTo(
                Enter.theValue(value).into(elements.getElement(fieldToFill + " field")),
                Click.on(elements.getElement("login button"))
        );
    }
}
