package com.lambdatest;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Cart pricing check on the LambdaTest eCommerce Playground.
 *
 * INTENTIONALLY FAILING - used to demo HyperExecute AI RCA. The test expects a
 * $100.00 promo price for the iPhone, but the store charges $123.20, so the
 * assertion fails with: expected [$100.00] but found [$123.20].
 * To make it pass, set EXPECTED_PROMO_PRICE to "$123.20".
 */
public class EcommerceCartPricingTest extends LambdaTestBase {

    private static final String BASE_URL = "https://ecommerce-playground.lambdatest.io";
    private static final String IPHONE_PRODUCT_URL = BASE_URL + "/index.php?route=product/product&product_id=55";
    private static final String CART_URL = BASE_URL + "/index.php?route=checkout/cart";
    private static final String EXPECTED_PROMO_PRICE = "$100.00";

    // Unit-price cell of the iPhone row in the cart table (the one whose footer holds the totals).
    private static final By IPHONE_UNIT_PRICE = By.xpath(
            "//table[tfoot[@id='checkout-total']]/tbody/tr[td/a[normalize-space()='iPhone']]"
                    + "/td[contains(@class,'text-end')][1]");

    @Test
    public void cartAppliesPromoPriceToIphone() {
        WebDriverWait wait = new WebDriverWait(driver, 20);

        driver.get(IPHONE_PRODUCT_URL);
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.tagName("h1"), "iPhone"));
        wait.until(ExpectedConditions.elementToBeClickable(By.id("button-cart"))).click();
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.tagName("body"), "You have added"));

        driver.get(CART_URL);
        String unitPrice = wait.until(ExpectedConditions.visibilityOfElementLocated(IPHONE_UNIT_PRICE))
                .getText().trim();

        Assert.assertEquals(unitPrice, EXPECTED_PROMO_PRICE,
                "iPhone unit price in cart does not match the promo price");
        Status = "passed";
    }
}
