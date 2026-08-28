package com.federico.screenplay.tasks;

import com.federico.screenplay.config.ConfiguredValue;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;

/**
 * Navigates to a URL resolved from serenity.conf (`pages.<key>`), so no test
 * ever hardcodes an address and switching environment needs no code change.
 */
public class NavigateTo implements Task {

    private final String pageKey;

    public NavigateTo(String pageKey) {
        this.pageKey = pageKey;
    }

    public static NavigateTo thePage(String pageKey) {
        return Tasks.instrumented(NavigateTo.class, pageKey);
    }

    @Override
    @Step("{0} navigates to the '#pageKey' page")
    public <T extends Actor> void performAs(T actor) {
        String url = ConfiguredValue.forProperty(
                "pages." + pageKey,
                "PAGE_URL_" + pageKey.toUpperCase(java.util.Locale.ROOT).replace('.', '_'));

        actor.attemptsTo(Open.url(url));
    }
}
