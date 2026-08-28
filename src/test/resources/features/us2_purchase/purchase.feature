@Epic:2-Shopping @US:2_Purchase
Feature: US2_Purchase

  @TC:10 @smoke
  Scenario: US2_Purchase - Buy an item and validate its price through checkout
    Given a "standard" user is logged in to the site
    Then the user reaches the products page titled "Products"
    And the cart shows 0 items
    When the user adds "sauce-labs-backpack" to the cart
    Then the cart shows 1 items
    And the price of "Sauce Labs Backpack" is "$29.99"
    When the user opens the cart
    Then the cart contains 1 line items
    When the user proceeds to checkout
    And the user completes the checkout details
    Then the order summary shows an item total of "Item total: $29.99"
    And the order summary shows a tax of "Tax: $2.40"
    And the order summary shows a total of "Total: $32.39"
    When the user confirms the purchase
    Then the user sees the confirmation "Thank you for your order!"
