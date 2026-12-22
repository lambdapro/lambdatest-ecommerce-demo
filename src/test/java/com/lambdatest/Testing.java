package com.lambdatest;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.springframework.context.annotation.Import;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URL;

public class Testing {


    private RemoteWebDriver driver;
    private String Status = "failed";

    @BeforeMethod
    public void setup(Method m, ITestContext ctx) throws MalformedURLException {
        String username = System.getenv("LT_USERNAME") == null ? "Your LT Username" : System.getenv("LT_USERNAME");
        String authkey = System.getenv("LT_ACCESS_KEY") == null ? "Your LT AccessKey" : System.getenv("LT_ACCESS_KEY");

        String hub = "hub.lambdatest.com/wd/hub";

        DesiredCapabilities caps = new DesiredCapabilities();
       // caps.setCapability("browserName", "Chrome");
        caps.setCapability("deviceName","Pixel 8 Pro");
        caps.setCapability("isRealMobile",true);

        caps.setCapability("version", "latest");
        caps.setCapability("build", "TestNG With Java");
        caps.setCapability("name", m.getName() + this.getClass().getName());
        caps.setCapability("plugin", "git-testng");
        caps.setCapability("performance",true);
        caps.setCapability("network", true);
        caps.setCapability("network.full.har", true);
        caps.setCapability("console", true);
        caps.setCapability("video", true);
        caps.setCapability("selenium_version", "3.13.0");
        caps.setCapability("w3c", false);
        caps.setCapability("smartUI.project", "lambdatest-demo");
        caps.setCapability("accessibility", true);
        //caps.setCapability("accessibility.wcagVersion", "wcag21a");
        caps.setCapability("accessibility.bestPractice", true);
        caps.setCapability("accessibility.needsReview", true);


        String[] Tags = new String[] { "Feature", "Tag", "Moderate" };
        caps.setCapability("tags", Tags);

        driver = new RemoteWebDriver(new URL("http://" + username + ":" + authkey + hub), caps);
    }


    @Test
    public void basicTest() throws InterruptedException {
        String spanText;
        System.out.println("Loading Url");

        driver.get("https://www.1800flowers.com");

        Thread.sleep(2000);

        WebElement Continue = driver.findElement(By.xpath("//button[@id='truste-consent-button']"));

        JavascriptExecutor jse = (JavascriptExecutor) driver;

        jse.executeScript("Continue.click();");
        Thread.sleep(2000);

        System.out.println("TestFinished");

    }

    @AfterMethod
    public void tearDown() {
        driver.executeScript("lambda-status=" + Status);
        driver.quit();
    }

}