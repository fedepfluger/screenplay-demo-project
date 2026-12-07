package com.screenplay.core.elements;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Catalogue of row elements (resolve all of them to count or scan). See
 * {@link Button} for the shape of a catalogue enum. {@link #getElement(String)}
 * is package-private: only {@link Element} calls it.
 */
public enum Row {

    TABLE("table", SelectorType.CSS, "table#example tbody tr");

    private final String key;
    private final SelectorType selectorType;
    private final String content;

    Row(String key, SelectorType selectorType, String content) {
        this.key = key;
        this.selectorType = selectorType;
        this.content = content;
    }

    static Target getElement(String key) {
        for (Row row : values()) {
            if (row.key.equalsIgnoreCase(key)) {
                return Target.the(row.key + " row")
                        .located(row.selectorType.by(row.content));
            }
        }
        throw new IllegalArgumentException("No row is mapped for '" + key + "'");
    }
}
