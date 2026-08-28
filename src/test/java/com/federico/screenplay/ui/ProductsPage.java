package com.federico.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ProductsPage {

    public static final Target PAGE_TITLE = Target.the("page title")
            .located(By.className("title"));

    public static final Target PRODUCT_ITEMS = Target.the("product items")
            .located(By.className("inventory_item"));

    public static final Target CART_LINK = Target.the("shopping cart link")
            .located(By.className("shopping_cart_link"));

    public static final Target CART_BADGE = Target.the("shopping cart badge")
            .located(By.className("shopping_cart_badge"));

    /** Add-to-cart button for a product, by its slug (e.g. "sauce-labs-backpack"). */
    public static Target addToCartButtonFor(String productSlug) {
        return Target.the("add to cart button for " + productSlug)
                .located(By.id("add-to-cart-" + productSlug));
    }

    /** Price label of a product, located from its name. */
    public static Target priceOf(String productName) {
        return Target.the("price of " + productName)
                .located(By.xpath("//div[@class='inventory_item_name ' or @class='inventory_item_name']"
                        + "[normalize-space()='" + productName + "']"
                        + "/ancestor::div[@class='inventory_item']"
                        + "//div[@class='inventory_item_price']"));
    }
}
