package com.federico.screenplay.abilities;

import com.federico.screenplay.config.ConfiguredValue;
import net.serenitybdd.screenplay.Ability;
import net.serenitybdd.screenplay.Actor;

import java.util.Locale;

/**
 * Gives an actor a set of credentials, resolved at runtime.
 *
 * Credentials are NEVER hardcoded here. The ability only knows a profile name
 * ("standard", "locked", "invalid") and resolves each field in this order:
 *
 *   1. Environment variable  SAUCE_<PROFILE>_<FIELD>   (e.g. SAUCE_STANDARD_PASSWORD)
 *   2. serenity.conf         environments.<env>.users.<profile>.<field>
 *
 * The environment variable always wins, so CI injects real secrets without
 * touching the repository, and a missing value fails loudly rather than
 * silently logging someone in as the wrong user.
 *
 * Note: the two-step resolution is done here rather than with HOCON's
 * `field = ${?VAR}` override syntax, because Serenity cannot resolve those
 * delayed merges and silently discards the whole serenity.conf when it finds one.
 */
public class Authenticate implements Ability {

    private static final String ENV_PREFIX = "SAUCE";

    private final String profile;
    private final String username;
    private final String password;

    public Authenticate(String profile) {
        this.profile = profile;
        this.username = resolve(profile, "username");
        this.password = resolve(profile, "password");
    }

    public static Authenticate asA(String profile) {
        return new Authenticate(profile);
    }

    public static Authenticate as(Actor actor) {
        Authenticate ability = actor.abilityTo(Authenticate.class);
        if (ability == null) {
            throw new IllegalStateException(
                    "Actor " + actor.getName() + " has no credentials. "
                            + "Give them the Authenticate ability first.");
        }
        return ability;
    }

    private static String resolve(String profile, String field) {
        String variableName = String.join("_",
                ENV_PREFIX, profile.toUpperCase(Locale.ROOT), field.toUpperCase(Locale.ROOT));

        return ConfiguredValue.forProperty("users." + profile + "." + field, variableName);
    }

    public String profile() { return profile; }

    public String username() { return username; }

    public String password() { return password; }

}
