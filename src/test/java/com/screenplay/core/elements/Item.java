package com.screenplay.core.elements;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Catalogue of item elements (repeated rows/cards; resolve all of them to
 * count). See {@link Button} for the shape of a catalogue enum.
 * {@link #getElement(String)} is package-private: only {@link Element} calls it.
 */
public enum Item {

    CART("cart", SelectorType.CLASS_NAME, "cart_item");

    private final String key;
    private final SelectorType selectorType;
    private final String content;

    Item(String key, SelectorType selectorType, String content) {
        this.key = key;
        this.selectorType = selectorType;
        this.content = content;
    }

    static Target getElement(String key) {
        for (Item item : values()) {
            if (item.key.equalsIgnoreCase(key)) {
                return Target.the(item.key + " item")
                        .located(item.selectorType.by(item.content));
            }
        }
        throw new IllegalArgumentException("No item is mapped for '" + key + "'");
    }
}
