package com.screenplay.core.elements;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Builds dynamic elements that need TWO runtime values.
 *
 * Reached from {@link Element} when the description carries two sets of single
 * quotes. The first quoted content arrives as {@code text} and the second as
 * {@code section}; they are injected into the selector's {@code %s} and
 * {@code %S} placeholders respectively. The replacement is literal (not
 * {@code String.format}), so {@code %S} does not upper-case its value.
 *
 * {@code element} is parsed exactly like the no-quote case: the last word is the
 * element type, the rest (trimmed) is the key.
 */
public class ElementConstructor2 {

    Target getElement(String element, String text, String section) {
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
            case "cell" -> Cell.getElement(key, text, section);
            default -> throw new IllegalArgumentException("Unknown dynamic element type: '" + type + "'");
        };
    }

    /**
     * Dynamic cells: {@code %s} is replaced with {@code text} (the row) and
     * {@code %S} with {@code section} (the column header). Example catalogue -
     * adapt the selectors to the real pages that need two values.
     */
    enum Cell {

        CELL("cell", SelectorType.XPATH,
                "//table//tr[td[normalize-space()='%s']]"
                        + "/td[count(//table//th[normalize-space()='%S']/preceding-sibling::th) + 1]");

        private final String key;
        private final SelectorType selectorType;
        private final String content;

        Cell(String key, SelectorType selectorType, String content) {
            this.key = key;
            this.selectorType = selectorType;
            this.content = content;
        }

        static Target getElement(String key, String text, String section) {
            for (Cell cell : values()) {
                if (cell.key.equalsIgnoreCase(key)) {
                    String located = cell.content.replace("%s", text).replace("%S", section);
                    return Target.the(cell.key + " '" + text + "' / '" + section + "'")
                            .located(cell.selectorType.by(located));
                }
            }
            throw new IllegalArgumentException("No dynamic cell is mapped for '" + key + "'");
        }
    }
}
