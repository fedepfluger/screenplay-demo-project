package com.screenplay.core.api;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/**
 * Builds a request body from a base JSON payload plus per-field overrides, so a
 * single base file (e.g. "valid.json") feeds many scenarios instead of one file
 * per variation.
 *
 * Override value conventions:
 *   - {@code *}      the wildcard: keep the base value (and its type) untouched
 *   - {@code empty}  an empty string
 *   - {@code null}   a JSON null
 *   - anything else  a literal value, coerced for known numeric/boolean fields
 *
 * The wildcard is what makes a Scenario Outline able to change one field at a
 * time: list every field, mark all but one as {@code *}.
 */
public final class BodyOverrides {

    public static final String WILDCARD = "*";

    private static final Set<String> DATE_FIELDS = Set.of("checkin", "checkout");

    private BodyOverrides() {
    }

    @SuppressWarnings("unchecked")
    public static String apply(String baseJson, Map<String, String> overrides) {
        Map<String, Object> body = Json.toMap(baseJson);

        overrides.forEach((field, raw) -> {
            if (WILDCARD.equals(raw)) {
                return;
            }
            Object value = resolve(field, raw);
            if (DATE_FIELDS.contains(field)) {
                Object dates = body.computeIfAbsent("bookingdates", key -> new LinkedHashMap<String, Object>());
                if (dates instanceof Map) {
                    ((Map<String, Object>) dates).put(field, value);
                }
            } else {
                body.put(field, value);
            }
        });

        return Json.from(body);
    }

    /**
     * Removes fields from a base payload. A cell marked {@code *} keeps the
     * field; any other value removes it - so a Scenario Outline can drop one
     * field at a time. Removing {@code bookingdates} drops the whole nested
     * object; removing {@code checkin}/{@code checkout} drops just that key.
     */
    @SuppressWarnings("unchecked")
    public static String removing(String baseJson, Map<String, String> fields) {
        Map<String, Object> body = Json.toMap(baseJson);

        fields.forEach((field, marker) -> {
            if (WILDCARD.equals(marker)) {
                return;
            }
            if (DATE_FIELDS.contains(field)) {
                Object dates = body.get("bookingdates");
                if (dates instanceof Map) {
                    ((Map<String, Object>) dates).remove(field);
                }
            } else {
                body.remove(field);
            }
        });

        return Json.from(body);
    }

    /**
     * Adds (or sets) fields at a dot-path, creating nested objects as needed -
     * e.g. {@code bookingdates.checkin}. A cell marked {@code *} is skipped, so a
     * Scenario Outline can add one path at a time. The leaf name drives the same
     * type coercion as {@link #apply}.
     */
    @SuppressWarnings("unchecked")
    public static String add(String baseJson, Map<String, String> pathValues) {
        Map<String, Object> body = Json.toMap(baseJson);

        pathValues.forEach((path, raw) -> {
            if (WILDCARD.equals(raw)) {
                return;
            }
            String[] segments = path.split("\\.");
            Map<String, Object> node = body;
            for (int i = 0; i < segments.length - 1; i++) {
                Object child = node.get(segments[i]);
                if (!(child instanceof Map)) {
                    child = new LinkedHashMap<String, Object>();
                    node.put(segments[i], child);
                }
                node = (Map<String, Object>) child;
            }
            String leaf = segments[segments.length - 1];
            node.put(leaf, resolve(leaf, raw));
        });

        return Json.from(body);
    }

    private static Object resolve(String field, String raw) {
        if ("empty".equalsIgnoreCase(raw)) {
            return "";
        }
        if ("null".equalsIgnoreCase(raw)) {
            return null;
        }
        if ("totalprice".equals(field)) {
            try {
                return Integer.valueOf(raw);
            } catch (NumberFormatException keepAsString) {
                return raw;
            }
        }
        if ("depositpaid".equals(field) && ("true".equalsIgnoreCase(raw) || "false".equalsIgnoreCase(raw))) {
            return Boolean.valueOf(raw);
        }
        return raw;
    }
}
