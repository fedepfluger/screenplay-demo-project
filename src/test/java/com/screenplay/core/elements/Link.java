package com.screenplay.core.elements;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Catalogue of link elements. See {@link Button} for the shape of a catalogue
 * enum. {@link #getElement(String)} is package-private: only {@link Element}
 * calls it.
 */
public enum Link {

    CART("cart", SelectorType.CLASS_NAME, "shopping_cart_link");

    private final String key;
    private final SelectorType selectorType;
    private final String content;

    Link(String key, SelectorType selectorType, String content) {
        this.key = key;
        this.selectorType = selectorType;
        this.content = content;
    }

    static Target getElement(String key) {
        for (Link link : values()) {
            if (link.key.equalsIgnoreCase(key)) {
                return Target.the(link.key + " link")
                        .located(link.selectorType.by(link.content));
            }
        }
        throw new IllegalArgumentException("No link is mapped for '" + key + "'");
    }
}
