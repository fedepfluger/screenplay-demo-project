package com.screenplay.core.elements;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Builds dynamic elements that need ONE runtime value.
 *
 * Reached from {@link Element} when the description carries one set of single
 * quotes. The quoted content arrives as {@code text} and is injected into the
 * selector's {@code %s} placeholder.
 *
 * {@code element} is parsed exactly like the no-quote case: the last word is the
 * element type (the nested catalogue to call), the rest (trimmed) is the key.
 * The nested catalogues are this class's own - separate from the static enums -
 * because their selectors are templates, not finished locators.
 */
public class ElementConstructor {

    Target getElement(String element, String text) {
        // The element may arrive with text before and after the quotes, so
        // collapse any run of whitespace to a single space before parsing.
        String description = element.trim().replaceAll("\\s+", " ");
        int lastSpace = description.lastIndexOf(' ');
        if (lastSpace < 0) {
            throw new IllegalArgumentException(
                    "A dynamic element description needs a type as its last word: '" + element + "'");
        }
        String type = description.substring(lastSpace + 1).trim();
        String key = description.substring(0, lastSpace).trim();
        return switch (type.toLowerCase()) {
            case "button" -> Button.getElement(key, text);
            case "label" -> Label.getElement(key, text);
            default -> throw new IllegalArgumentException("Unknown dynamic element type: '" + type + "'");
        };
    }

    /** Dynamic buttons: {@code %s} is replaced with the runtime value. */
    enum Button {

        ADD_TO_CART("add to cart", SelectorType.ID, "add-to-cart-%s");

        private final String key;
        private final SelectorType selectorType;
        private final String content;

        Button(String key, SelectorType selectorType, String content) {
            this.key = key;
            this.selectorType = selectorType;
            this.content = content;
        }

        static Target getElement(String key, String text) {
            for (Button button : values()) {
                if (button.key.equalsIgnoreCase(key)) {
                    return Target.the(button.key + " button for '" + text + "'")
                            .located(button.selectorType.by(button.content.replace("%s", text)));
                }
            }
            throw new IllegalArgumentException("No dynamic button is mapped for '" + key + "'");
        }
    }

    /** Dynamic labels: {@code %s} is replaced with the runtime value. */
    enum Label {

        PRICE("price", SelectorType.XPATH,
                "//div[@class='inventory_item_name ' or @class='inventory_item_name']"
                        + "[normalize-space()='%s']"
                        + "/ancestor::div[@class='inventory_item']"
                        + "//div[@class='inventory_item_price']");

        private final String key;
        private final SelectorType selectorType;
        private final String content;

        Label(String key, SelectorType selectorType, String content) {
            this.key = key;
            this.selectorType = selectorType;
            this.content = content;
        }

        static Target getElement(String key, String text) {
            for (Label label : values()) {
                if (label.key.equalsIgnoreCase(key)) {
                    return Target.the(label.key + " of '" + text + "'")
                            .located(label.selectorType.by(label.content.replace("%s", text)));
                }
            }
            throw new IllegalArgumentException("No dynamic label is mapped for '" + key + "'");
        }
    }
}
