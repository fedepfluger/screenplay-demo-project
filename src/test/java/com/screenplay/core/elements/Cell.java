package com.screenplay.core.elements;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Catalogue of (static) cell elements - a fixed column of cells, resolved all
 * at once. See {@link Button} for the shape of a catalogue enum.
 * {@link #getElement(String)} is package-private: only {@link Element} calls it.
 *
 * Not to be confused with {@link ElementConstructor2}'s nested dynamic cell,
 * which is located from two runtime values.
 */
public enum Cell {

    AGE_COLUMN("age column", SelectorType.CSS, "table#example tbody tr td:nth-child(4)");

    private final String key;
    private final SelectorType selectorType;
    private final String content;

    Cell(String key, SelectorType selectorType, String content) {
        this.key = key;
        this.selectorType = selectorType;
        this.content = content;
    }

    static Target getElement(String key) {
        for (Cell cell : values()) {
            if (cell.key.equalsIgnoreCase(key)) {
                return Target.the(cell.key + " cell")
                        .located(cell.selectorType.by(cell.content));
            }
        }
        throw new IllegalArgumentException("No cell is mapped for '" + key + "'");
    }
}
