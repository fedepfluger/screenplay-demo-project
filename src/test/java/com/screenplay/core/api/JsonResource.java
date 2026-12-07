package com.screenplay.core.api;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/**
 * Loads request JSON payloads from the test resources, by endpoint name and
 * variant, to keep large/nested bodies out of the feature files:
 *
 *   src/test/resources/api/requests/<endpoint>/<variant>.json
 *
 * Small bodies (a couple of fields) are better built from a table in the
 * feature itself; these files are for the cases where a table would be ugly.
 * Responses are validated by contract - see the JSON schemas under
 * api/schemas/<endpoint>/ - not by loading an expected-content file.
 */
public final class JsonResource {

    private JsonResource() {
    }

    /** Raw request body, sent verbatim so field types stay exactly as written. */
    public static String requestBody(String endpoint, String variant) {
        return read("api/requests/" + endpoint + "/" + variant + ".json");
    }

    private static String read(String classpathLocation) {
        ClassLoader loader = Thread.currentThread().getContextClassLoader();
        try (InputStream in = loader.getResourceAsStream(classpathLocation)) {
            if (in == null) {
                throw new IllegalArgumentException("Payload not found on the classpath: " + classpathLocation);
            }
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        } catch (java.io.IOException e) {
            throw new IllegalStateException("Could not read payload: " + classpathLocation, e);
        }
    }
}
