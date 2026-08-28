package com.federico.screenplay.stepdefinitions;

import com.federico.screenplay.questions.TheTable;
import com.federico.screenplay.tasks.FilterTheTable;
import com.federico.screenplay.tasks.NavigateTo;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;

import java.util.List;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class DataTableStepDefinitions {

    @Given("the user is on the data tables page")
    public void theUserIsOnTheDataTablesPage() {
        OnStage.theActorCalled("the user").attemptsTo(NavigateTo.thePage("data.tables"));
    }

    @When("the user filters the table by {string}")
    public void theUserFiltersTheTableBy(String searchTerm) {
        OnStage.theActorInTheSpotlight().attemptsTo(FilterTheTable.by(searchTerm));
    }

    @Then("the table columns are:")
    public void theTableColumnsAre(DataTable expectedColumns) {
        // A single wide row cannot be auto-converted to List<String>; take row 0 explicitly.
        List<String> columns = expectedColumns.asLists().get(0);

        OnStage.theActorInTheSpotlight().should(
                seeThat("the table columns", TheTable.columnHeaders(), equalTo(columns)));
    }

    @Then("the table shows {int} rows")
    public void theTableShowsRows(int expectedRows) {
        OnStage.theActorInTheSpotlight().should(
                seeThat("the row count", TheTable.rowCount(), equalTo(expectedRows)));
    }

    @Then("every row contains the word {string}")
    public void everyRowContainsTheWord(String term) {
        OnStage.theActorInTheSpotlight().should(
                seeThat("every row contains '" + term + "'", TheTable.everyRowContains(term), equalTo(true)));
    }

    @Then("the Age column is right aligned")
    public void theAgeColumnIsRightAligned() {
        OnStage.theActorInTheSpotlight().should(
                seeThat("the Age column alignment", TheTable.ageColumnIsRightAligned(), equalTo(true)));
    }
}
