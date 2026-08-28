package com.federico.screenplay.config;

import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.thucydides.model.environment.SystemEnvironmentVariables;
import net.thucydides.model.util.EnvironmentVariables;

import java.util.Optional;

/**
 * Single entry point for every externalised value (URLs, credentials, test data).
 *
 * Resolution order:
 *   1. Environment variable  (injected by CI, or a local .env - never committed)
 *   2. serenity.conf         environments.<env>.<path>
 *
 * The environment variable always wins, and a value that is configured in
 * neither place fails loudly instead of silently using a wrong default.
 *
 * Nothing sensitive is ever hardcoded in a step definition, a task or a
 * feature file - those only ever refer to values by name.
 */
public final class ConfiguredValue {

    private ConfiguredValue() {
    }

    public static String forProperty(String configurationPath, String environmentVariable) {
        String fromEnvironment = System.getenv(environmentVariable);
        if (fromEnvironment != null && !fromEnvironment.isBlank()) {
            return fromEnvironment;
        }
        return fromConfiguration(configurationPath)
                .orElseThrow(() -> new MissingConfigurationException(configurationPath, environmentVariable));
    }

    private static Optional<String> fromConfiguration(String configurationPath) {
        EnvironmentVariables environmentVariables = SystemEnvironmentVariables.createEnvironmentVariables();
        return EnvironmentSpecificConfiguration.from(environmentVariables)
                .getOptionalProperty(configurationPath);
    }

    public static class MissingConfigurationException extends RuntimeException {
        MissingConfigurationException(String configurationPath, String environmentVariable) {
            super("Missing configuration '" + configurationPath + "'. "
                    + "Set the " + environmentVariable + " environment variable, "
                    + "or add " + configurationPath + " to serenity.conf. See .env.example.");
        }
    }
}
