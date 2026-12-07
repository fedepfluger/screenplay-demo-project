package com.screenplay.core.questions;

import com.screenplay.core.elements.Element;
import net.serenitybdd.screenplay.Question;

import java.util.List;
import java.util.stream.Collectors;

public class TheTable {

    public static Question<List<String>> columnHeaders() {
        return actor -> new Element().getElement("table column header").resolveAllFor(actor)
                .stream()
                .map(element -> element.getText().trim())
                .collect(Collectors.toList());
    }

    public static Question<Integer> rowCount() {
        return actor -> new Element().getElement("table row").resolveAllFor(actor).size();
    }

    /** True when every visible row contains the given term. */
    public static Question<Boolean> everyRowContains(String term) {
        return actor -> new Element().getElement("table row").resolveAllFor(actor)
                .stream()
                .allMatch(row -> row.getText().contains(term));
    }

    /** True when every Age cell is right-aligned (DataTables marks these dt-type-numeric). */
    public static Question<Boolean> ageColumnIsRightAligned() {
        return actor -> new Element().getElement("age column cell").resolveAllFor(actor)
                .stream()
                .allMatch(cell -> {
                    String cssClass = cell.getAttribute("class");
                    return cssClass != null && cssClass.contains("dt-type-numeric");
                });
    }
}
