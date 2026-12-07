package com.screenplay.core.elements;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Catalogue of label elements (read-only text: errors, totals, confirmations).
 *
 * See {@link Button} for the shape of a catalogue enum. {@link #getElement(String)}
 * is package-private: only {@link Element} calls it.
 */
public enum Label {

    ERROR("error", SelectorType.CSS, "[data-test='error']"),
    ITEM_TOTAL("item total", SelectorType.CSS, "[data-test='subtotal-label']"),
    TAX("tax", SelectorType.CSS, "[data-test='tax-label']"),
    TOTAL("total", SelectorType.CSS, "[data-test='total-label']"),
    CONFIRMATION("confirmation", SelectorType.CSS, "[data-test='complete-header']");

    private final String key;
    private final SelectorType selectorType;
    private final String content;

    Label(String key, SelectorType selectorType, String content) {
        this.key = key;
        this.selectorType = selectorType;
        this.content = content;
    }

    static Target getElement(String key) {
        for (Label label : values()) {
            if (label.key.equalsIgnoreCase(key)) {
                return Target.the(label.key + " label")
                        .located(label.selectorType.by(label.content));
            }
        }
        throw new IllegalArgumentException("No label is mapped for '" + key + "'");
    }
}
