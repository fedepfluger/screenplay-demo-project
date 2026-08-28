package com.federico.screenplay.config;

/**
 * Personal details used at checkout.
 *
 * These are deliberately NOT written in the feature file: personal data does
 * not belong in a spec that lives in version control. The feature says "the
 * user completes the checkout details" and the actual values come from the
 * environment (see .env.example) or from serenity.conf.
 */
public final class CheckoutCustomer {

    private CheckoutCustomer() {
    }

    public static String firstName() {
        return ConfiguredValue.forProperty("checkout.customer.first.name", "CHECKOUT_FIRST_NAME");
    }

    public static String lastName() {
        return ConfiguredValue.forProperty("checkout.customer.last.name", "CHECKOUT_LAST_NAME");
    }

    public static String postalCode() {
        return ConfiguredValue.forProperty("checkout.customer.postal.code", "CHECKOUT_POSTAL_CODE");
    }
}
