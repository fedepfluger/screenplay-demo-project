package com.federico.screenplay.questions;

import com.federico.screenplay.ui.DataTablesPage;
import net.serenitybdd.screenplay.Question;

import java.util.List;
import java.util.stream.Collectors;

public class TheTable {

    public static Question<List<String>> columnHeaders() {
        return actor -> DataTablesPage.COLUMN_HEADERS.resolveAllFor(actor)
                .stream()
                .map(element -> element.getText().trim())
                .collect(Collectors.toList());
    }

    public static Question<Integer> rowCount() {
        return actor -> DataTablesPage.TABLE_ROWS.resolveAllFor(actor).size();
    }

    /** True when every visible row contains the given term. */
    public static Question<Boolean> everyRowContains(String term) {
        return actor -> DataTablesPage.TABLE_ROWS.resolveAllFor(actor)
                .stream()
                .allMatch(row -> row.getText().contains(term));
    }

    /** True when every Age cell is right-aligned (DataTables marks these dt-type-numeric). */
    public static Question<Boolean> ageColumnIsRightAligned() {
        return actor -> DataTablesPage.AGE_CELLS.resolveAllFor(actor)
                .stream()
                .allMatch(cell -> {
                    String cssClass = cell.getAttribute("class");
                    return cssClass != null && cssClass.contains("dt-type-numeric");
                });
    }
}
