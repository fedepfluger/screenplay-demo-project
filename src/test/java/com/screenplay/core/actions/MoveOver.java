package com.screenplay.core.actions;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

/**
 * Moves the mouse over an element (a hover), without clicking it.
 *
 * Uses Selenium's {@link Actions#moveToElement} against the actor's driver.
 * Unlike a native click (see {@link JsClick}), a plain hover is not affected by
 * the saucedemo input quirk, so the standard Actions API is fine here.
 */
public class MoveOver implements Interaction {

    private final Target target;

    public MoveOver(Target target) {
        this.target = target;
    }

    public static MoveOver to(Target target) {
        return Tasks.instrumented(MoveOver.class, target);
    }

    @Override
    @Step("{0} moves the mouse over #target")
    public <T extends Actor> void performAs(T actor) {
        WebElement element = target.resolveFor(actor);
        new Actions(BrowseTheWeb.as(actor).getDriver())
                .moveToElement(element)
                .perform();
    }
}
