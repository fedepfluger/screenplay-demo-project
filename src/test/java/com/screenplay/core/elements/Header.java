package com.screenplay.core.elements;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Catalogue of header elements (e.g. table column headers; resolve all of them
 * to read the set). See {@link Button} for the shape of a catalogue enum.
 * {@link #getElement(String)} is package-private: only {@link Element} calls it.
 */
public enum Header {

    TABLE_COLUMN("table column", SelectorType.CSS, "table#example thead th");

    private final String key;
    private final SelectorType selectorType;
    private final String content;

    Header(String key, SelectorType selectorType, String content) {
        this.key = key;
        this.selectorType = selectorType;
        this.content = content;
    }

    static Target getElement(String key) {
        for (Header header : values()) {
            if (header.key.equalsIgnoreCase(key)) {
                return Target.the(header.key + " header")
                        .located(header.selectorType.by(header.content));
            }
        }
        throw new IllegalArgumentException("No header is mapped for '" + key + "'");
    }
}
