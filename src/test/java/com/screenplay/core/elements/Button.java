package com.screenplay.core.elements;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Catalogue of button elements.
 *
 * Each constant is a button we interact with: a {@code key} (the word used in a
 * feature, e.g. "login", "continue"), the {@link SelectorType} and the selector
 * {@code content} that defines it.
 *
 * {@link #getElement(String)} is package-private on purpose: it is only ever
 * called from {@link Element}, which is responsible for parsing the request.
 */
public enum Button {

    LOGIN("login", SelectorType.ID, "login-button"),
    CONTINUE("continue", SelectorType.ID, "continue"),
    FINISH("finish", SelectorType.ID, "finish"),
    CHECKOUT("checkout", SelectorType.ID, "checkout");

    private final String key;
    private final SelectorType selectorType;
    private final String content;

    Button(String key, SelectorType selectorType, String content) {
        this.key = key;
        this.selectorType = selectorType;
        this.content = content;
    }

    static Target getElement(String key) {
        for (Button button : values()) {
            if (button.key.equalsIgnoreCase(key)) {
                return Target.the(button.key + " button")
                        .located(button.selectorType.by(button.content));
            }
        }
        throw new IllegalArgumentException("No button is mapped for '" + key + "'");
    }
}
