package com.lambdatest;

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

import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URL;

public class EcommerceLoginAccessibilityTest {

    private RemoteWebDriver driver;
    private String Status = "failed";

    @BeforeMethod
    public void setup(Method m, ITestContext ctx) throws MalformedURLException {
        Status = "failed";
        String username = System.getenv("LT_USERNAME") == null ? "Your LT Username" : System.getenv("LT_USERNAME");
        String authkey = System.getenv("LT_ACCESS_KEY") == null ? "Your LT AccessKey" : System.getenv("LT_ACCESS_KEY");
        ;
        String hub = "@hub.lambdatest.com/wd/hub";

        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("browserName", "Chrome");
        caps.setCapability("version", "latest");
        caps.setCapability("build", "TestNG With Java");
        caps.setCapability("name", m.getName() + this.getClass().getName());
        caps.setCapability("plugin", "git-testng");
        caps.setCapability("performance",true);
        caps.setCapability("network", true);
        caps.setCapability("console", true);
        caps.setCapability("video", true);
        caps.setCapability("w3c", true);
        caps.setCapability("accessibility", true);
        //caps.setCapability("accessibility.wcagVersion", "wcag21a");
        caps.setCapability("accessibility.bestPractice", true);
        caps.setCapability("accessibility.needsReview", true);
        caps.setCapability("visual", true); // required for the smartui.takeScreenshot hook
        caps.setCapability("smartUI.project",  "par");




        String[] Tags = new String[] { "Feature", "Tag", "Moderate" };
        caps.setCapability("tags", Tags);

        driver = new RemoteWebDriver(new URL("http://" + username + ":" + authkey + hub), caps);
    }


    /**
     * Invalid login on the LambdaTest eCommerce Playground shows the OpenCart warning.
     * Runs with accessibility scanning on, and captures a SmartUI screenshot of the login page.
     */
    @Test
    public void invalidLoginShowsWarning() {
        WebDriverWait wait = new WebDriverWait(driver, 20);

        driver.get("https://ecommerce-playground.lambdatest.io/index.php?route=account/login");
        WebElement email = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("input-email")));

        driver.executeScript("smartui.takeScreenshot=login-page");

        // Unique address per run: OpenCart locks an e-mail after repeated failed logins.
        email.sendKeys("qa-" + System.currentTimeMillis() + "@example.com");
        driver.findElement(By.id("input-password")).sendKeys("not-the-password");
        driver.findElement(By.cssSelector("#form-login button[type='submit']")).click();

        // The form posts over AJAX and renders the error into the #alert container.
        boolean warningShown = wait.until(ExpectedConditions.textToBePresentInElementLocated(
                By.id("alert"), "No match for E-Mail Address and/or Password"));
        Assert.assertTrue(warningShown, "Invalid-login warning was not displayed");
        Status = "passed";
    }

    @AfterMethod
    public void tearDown() {
        driver.executeScript("lambda-status=" + Status);
        driver.quit();
    }

}
