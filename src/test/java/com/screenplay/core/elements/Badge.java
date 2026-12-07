package com.screenplay.core.elements;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Catalogue of badge elements. See {@link Button} for the shape of a catalogue
 * enum. {@link #getElement(String)} is package-private: only {@link Element}
 * calls it.
 */
public enum Badge {

    CART("cart", SelectorType.CLASS_NAME, "shopping_cart_badge");

    private final String key;
    private final SelectorType selectorType;
    private final String content;

    Badge(String key, SelectorType selectorType, String content) {
        this.key = key;
        this.selectorType = selectorType;
        this.content = content;
    }

    static Target getElement(String key) {
        for (Badge badge : values()) {
            if (badge.key.equalsIgnoreCase(key)) {
                return Target.the(badge.key + " badge")
                        .located(badge.selectorType.by(badge.content));
            }
        }
        throw new IllegalArgumentException("No badge is mapped for '" + key + "'");
    }
}
