package com.lambdatest;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Storefront flows on the LambdaTest eCommerce Playground (OpenCart 4).
 */
public class EcommerceStorefrontTest extends LambdaTestBase {

    private static final String BASE_URL = "https://ecommerce-playground.lambdatest.io";
    private static final String IPHONE_PRODUCT_URL = BASE_URL + "/index.php?route=product/product&product_id=55";
    private static final String CART_URL = BASE_URL + "/index.php?route=checkout/cart";

    @Test
    public void searchReturnsMatchingProducts() {
        WebDriverWait wait = new WebDriverWait(driver, 20);

        driver.get(BASE_URL + "/");
        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input.pg-search-input[name='search']")));
        searchBox.sendKeys("iPhone");
        driver.findElement(By.cssSelector("button.pg-search-btn")).click();

        wait.until(ExpectedConditions.titleContains("Search - iPhone"));
        List<WebElement> titles = driver.findElements(By.cssSelector(".product-thumb h4.title a"));

        Assert.assertFalse(titles.isEmpty(), "Search for 'iPhone' returned no products");
        for (WebElement title : titles) {
            Assert.assertTrue(title.getText().toLowerCase().contains("iphone"),
                    "Unexpected search result: " + title.getText());
        }
        Status = "passed";
    }

    @Test
    public void addToCartShowsProductInCart() {
        WebDriverWait wait = new WebDriverWait(driver, 20);

        driver.get(IPHONE_PRODUCT_URL);
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.tagName("h1"), "iPhone"));
        wait.until(ExpectedConditions.elementToBeClickable(By.id("button-cart"))).click();

        // Add to cart is an AJAX call; wait for its success message before leaving the page.
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.tagName("body"), "You have added"));

        driver.get(CART_URL);
        List<WebElement> cartItems = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector("td.text-start a")));

        boolean iphoneInCart = cartItems.stream().anyMatch(a -> a.getText().contains("iPhone"));
        Assert.assertTrue(iphoneInCart, "iPhone was not found in the shopping cart");
        Status = "passed";
    }
}
