package com.federico.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CheckoutPage {

    public static final Target FIRST_NAME_FIELD = Target.the("first name field")
            .located(By.id("first-name"));

    public static final Target LAST_NAME_FIELD = Target.the("last name field")
            .located(By.id("last-name"));

    public static final Target POSTAL_CODE_FIELD = Target.the("postal code field")
            .located(By.id("postal-code"));

    public static final Target CONTINUE_BUTTON = Target.the("Continue button")
            .located(By.id("continue"));

    public static final Target ITEM_TOTAL = Target.the("item total")
            .located(By.cssSelector("[data-test='subtotal-label']"));

    public static final Target TAX = Target.the("tax amount")
            .located(By.cssSelector("[data-test='tax-label']"));

    public static final Target TOTAL = Target.the("order total")
            .located(By.cssSelector("[data-test='total-label']"));

    public static final Target FINISH_BUTTON = Target.the("Finish button")
            .located(By.id("finish"));

    public static final Target CONFIRMATION_HEADER = Target.the("order confirmation header")
            .located(By.cssSelector("[data-test='complete-header']"));
}
