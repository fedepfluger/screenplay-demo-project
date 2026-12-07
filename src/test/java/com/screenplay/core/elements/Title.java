package com.screenplay.core.elements;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Catalogue of title elements (page / section headings).
 *
 * See {@link Button} for the shape of a catalogue enum. {@link #getElement(String)}
 * is package-private: only {@link Element} calls it.
 */
public enum Title {

    PAGE("page", SelectorType.CLASS_NAME, "title");

    private final String key;
    private final SelectorType selectorType;
    private final String content;

    Title(String key, SelectorType selectorType, String content) {
        this.key = key;
        this.selectorType = selectorType;
        this.content = content;
    }

    static Target getElement(String key) {
        for (Title title : values()) {
            if (title.key.equalsIgnoreCase(key)) {
                return Target.the(title.key + " title")
                        .located(title.selectorType.by(title.content));
            }
        }
        throw new IllegalArgumentException("No title is mapped for '" + key + "'");
    }
}
