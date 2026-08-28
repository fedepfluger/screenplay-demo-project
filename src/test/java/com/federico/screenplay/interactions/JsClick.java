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
 * Clicks an element through the JavaScript engine instead of the WebDriver's
 * native pointer input.
 *
 * Needed on saucedemo.com: its React <button> handlers do not react to
 * ChromeDriver's native click (verified with plain Selenium - the element is
 * displayed, enabled, unobstructed, and the click is a no-op), while a
 * JavaScript click works. The login button is unaffected because it is an
 * <input type="submit"> that submits the form.
 *
 * Prefer the standard Click action everywhere else; reach for this only where
 * a native click has been proven not to work.
 */
public class JsClick implements Interaction {

    private final Target target;

    public JsClick(Target target) {
        this.target = target;
    }

    public static JsClick on(Target target) {
        return Tasks.instrumented(JsClick.class, target);
    }

    @Override
    @Step("{0} clicks on #target")
    public <T extends Actor> void performAs(T actor) {
        WebElement element = target.resolveFor(actor);
        JavascriptExecutor javascript = (JavascriptExecutor) BrowseTheWeb.as(actor).getDriver();
        javascript.executeScript("arguments[0].click();", element);
    }
}
