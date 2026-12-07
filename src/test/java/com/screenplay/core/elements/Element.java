package com.screenplay.core.elements;

import net.serenitybdd.screenplay.targets.Target;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Single entry point for resolving a {@link Target} from a human-readable
 * element description.
 *
 * The description is routed by how many sets of single quotes it carries:
 *
 * <ul>
 *   <li><b>no quotes</b> - a static element. The last word is the element
 *       <i>type</i> (the catalogue enum to call: {@code button}, {@code label},
 *       {@code title}, {@code field}, ...) and the rest of the text, trimmed, is
 *       the <i>key</i> to look up in that catalogue.
 *       <br>e.g. {@code "login button"} -> {@link Button#getElement Button.getElement("login")}
 *   <li><b>one set</b> of single quotes - a dynamic element with a single runtime
 *       value. The quoted content becomes {@code text}; the rest of the
 *       description (quotes removed) is parsed the same way and handed to
 *       {@link ElementConstructor#getElement(String, String)}.
 *       <br>e.g. {@code "price 'Sauce Labs Backpack' label"}
 *   <li><b>two sets</b> of single quotes - a dynamic element with two runtime
 *       values ({@code text} then {@code section}, left to right), handed to
 *       {@link ElementConstructor2#getElement(String, String, String)}.
 * </ul>
 *
 * The {@code getElement(...)} methods on the catalogues are package-private and
 * are only ever called from here.
 */
public class Element {

    private static final Pattern QUOTED = Pattern.compile("'([^']*)'");

    public Target getElement(String element) {
        int quoteSets = countSingleQuoteSets(element);
        List<String> values = quotedValues(element);
        String withoutQuotes = normalise(QUOTED.matcher(element).replaceAll(" "));

        return switch (quoteSets) {
            case 0 -> fromPlainText(withoutQuotes);
            case 1 -> new ElementConstructor().getElement(withoutQuotes, values.get(0));
            case 2 -> new ElementConstructor2().getElement(withoutQuotes, values.get(0), values.get(1));
            default -> throw new IllegalArgumentException(
                    "Unsupported number of single-quote sets (" + quoteSets + ") in: '" + element + "'");
        };
    }

    /**
     * No quotes: the last word is the element type, the rest (trimmed) is the key.
     */
    private Target fromPlainText(String element) {
        String description = element.trim();
        int lastSpace = description.lastIndexOf(' ');
        if (lastSpace < 0) {
            throw new IllegalArgumentException(
                    "An element description needs a type as its last word, e.g. "
                            + "\"login button\", but got: '" + element + "'");
        }
        String type = description.substring(lastSpace + 1).trim();
        String key = description.substring(0, lastSpace).trim();
        return dispatch(type, key);
    }

    private Target dispatch(String type, String key) {
        return switch (type.toLowerCase()) {
            case "button" -> Button.getElement(key);
            case "label" -> Label.getElement(key);
            case "title" -> Title.getElement(key);
            case "field" -> Field.getElement(key);
            case "link" -> Link.getElement(key);
            case "badge" -> Badge.getElement(key);
            case "item" -> Item.getElement(key);
            case "header" -> Header.getElement(key);
            case "row" -> Row.getElement(key);
            case "cell" -> Cell.getElement(key);
            default -> throw new IllegalArgumentException("Unknown element type: '" + type + "'");
        };
    }

    private List<String> quotedValues(String element) {
        List<String> values = new ArrayList<>();
        Matcher matcher = QUOTED.matcher(element);
        while (matcher.find()) {
            values.add(matcher.group(1));
        }
        return values;
    }

    /** Collapse runs of whitespace to a single space and trim the ends. */
    private String normalise(String text) {
        return text.replaceAll("\\s+", " ").trim();
    }

    /**
     * A "set" of single quotes is a pair. An odd number of quotes is treated as
     * a malformed description so callers fail loudly rather than silently.
     */
    private int countSingleQuoteSets(String element) {
        long quotes = element.chars().filter(c -> c == '\'').count();
        if (quotes % 2 != 0) {
            throw new IllegalArgumentException(
                    "Unbalanced single quotes in element description: '" + element + "'");
        }
        return (int) (quotes / 2);
    }
}
