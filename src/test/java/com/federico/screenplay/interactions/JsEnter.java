package com.federico.screenplay.interactions;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

/**
 * Types a value into a field by setting it through the DOM and firing the
 * input/change events React listens for.
 *
 * Needed on saucedemo's checkout form: WebDriver cannot focus those inputs.
 * Verified with plain Selenium - after element.click() or an Actions
 * moveToElement().click(), document.activeElement stays BODY, so sendKeys
 * writes nothing and the form submits empty. The native value setter plus
 * dispatched events works.
 *
 * Prefer the standard Enter action everywhere else; this is a documented
 * workaround for a specific, reproducible failure, not a default.
 */
public class JsEnter implements Interaction {

    private final String value;
    private final Target target;

    public JsEnter(String value, Target target) {
        this.value = value;
        this.target = target;
    }

    public static JsEnter theValue(String value, Target target) {
        return Tasks.instrumented(JsEnter.class, value, target);
    }

    @Override
    @Step("{0} enters '#value' into #target")
    public <T extends Actor> void performAs(T actor) {
        WebElement element = target.resolveFor(actor);
        JavascriptExecutor javascript = (JavascriptExecutor) BrowseTheWeb.as(actor).getDriver();

        javascript.executeScript(
                "const setter = Object.getOwnPropertyDescriptor("
                        + "window.HTMLInputElement.prototype, 'value').set;"
                        + "setter.call(arguments[0], arguments[1]);"
                        + "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));"
                        + "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
                element, value);
    }
}
