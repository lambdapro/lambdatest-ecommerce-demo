package com.lambdatest;

import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * Product search on the LambdaTest eCommerce Playground in Chrome on a real Android device.
 * Needs Real Device Automation on the LambdaTest plan.
 */
public class EcommerceMobileSearchTest {

    private static final String SEARCH_URL =
            "https://ecommerce-playground.lambdatest.io/index.php?route=product/search&search=iPhone";

    private RemoteWebDriver driver;
    private String Status = "failed";

    @BeforeMethod
    public void setup(Method m, ITestContext ctx) throws MalformedURLException {
        Status = "failed";
        String username = System.getenv("LT_USERNAME") == null ? "Your LT Username" : System.getenv("LT_USERNAME");
        String authkey = System.getenv("LT_ACCESS_KEY") == null ? "Your LT AccessKey" : System.getenv("LT_ACCESS_KEY");
        String hub = "@mobile-hub.lambdatest.com/wd/hub";

        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("deviceName", "Pixel.*");
        caps.setCapability("platformName", "Android");
        caps.setCapability("platformVersion", "11");
        caps.setCapability("isRealMobile", true);
        caps.setCapability("build", "TestNG With Java");
        caps.setCapability("name", m.getName() + " - " + this.getClass().getSimpleName());
        caps.setCapability("plugin", "git-testng");

        String[] tags = new String[] { "Feature", "Tag", "Moderate" };
        caps.setCapability("tags", tags);

        driver = new RemoteWebDriver(new URL("http://" + username + ":" + authkey + hub), caps);
    }

    @Test
    public void mobileSearchOpensProductPage() {
        // Real devices can be slower to render than desktop VMs.
        WebDriverWait wait = new WebDriverWait(driver, 30);

        driver.get(SEARCH_URL);
        wait.until(ExpectedConditions.titleContains("Search - iPhone"));
        List<WebElement> titles = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector(".product-thumb h4.title a")));

        Assert.assertFalse(titles.isEmpty(), "Search for 'iPhone' returned no products on mobile");
        for (WebElement title : titles) {
            Assert.assertTrue(title.getText().toLowerCase().contains("iphone"),
                    "Unexpected search result on mobile: " + title.getText());
        }

        // Open the first result and confirm the product page loads.
        driver.get(titles.get(0).getAttribute("href"));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.tagName("h1"), "iPhone"));
        Assert.assertTrue(driver.findElement(By.id("button-cart")).isDisplayed(),
                "Add to Cart button is not visible on the mobile product page");
        Status = "passed";
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.executeScript("lambda-status=" + Status);
            driver.quit();
        }
    }
}
