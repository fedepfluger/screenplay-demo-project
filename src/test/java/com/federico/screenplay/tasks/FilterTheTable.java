package com.federico.screenplay.tasks;

import com.federico.screenplay.ui.DataTablesPage;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;

public class FilterTheTable implements Task {

    private final String searchTerm;

    public FilterTheTable(String searchTerm) {
        this.searchTerm = searchTerm;
    }

    public static FilterTheTable by(String searchTerm) {
        return Tasks.instrumented(FilterTheTable.class, searchTerm);
    }

    @Override
    @Step("{0} filters the table by '#searchTerm'")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Enter.theValue(searchTerm).into(DataTablesPage.SEARCH_FIELD));
    }
}
