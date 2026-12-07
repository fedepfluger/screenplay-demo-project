package com.screenplay.core.elements;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Catalogue of input field elements.
 *
 * See {@link Button} for the shape of a catalogue enum. {@link #getElement(String)}
 * is package-private: only {@link Element} calls it.
 */
public enum Field {

    USERNAME("username", SelectorType.ID, "user-name"),
    PASSWORD("password", SelectorType.ID, "password"),
    FIRST_NAME("first name", SelectorType.ID, "first-name"),
    LAST_NAME("last name", SelectorType.ID, "last-name"),
    POSTAL_CODE("postal code", SelectorType.ID, "postal-code"),
    TABLE_SEARCH("table search", SelectorType.ID, "dt-search-0");

    private final String key;
    private final SelectorType selectorType;
    private final String content;

    Field(String key, SelectorType selectorType, String content) {
        this.key = key;
        this.selectorType = selectorType;
        this.content = content;
    }

    static Target getElement(String key) {
        for (Field field : values()) {
            if (field.key.equalsIgnoreCase(key)) {
                return Target.the(field.key + " field")
                        .located(field.selectorType.by(field.content));
            }
        }
        throw new IllegalArgumentException("No field is mapped for '" + key + "'");
    }
}
