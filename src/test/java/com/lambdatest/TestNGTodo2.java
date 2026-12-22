package com.lambdatest;

import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileBy;
import io.appium.java_client.MobileElement;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.SessionId;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestNGTodo2 {

    private RemoteWebDriver driver;
    private String Status = "failed";

    @BeforeMethod
    public void setup(Method m, ITestContext ctx) throws MalformedURLException {
        String username = System.getenv("LT_USERNAME") == null ? "Your LT Username" : System.getenv("LT_USERNAME");
        String authkey = System.getenv("LT_ACCESS_KEY") == null ? "Your LT AccessKey" : System.getenv("LT_ACCESS_KEY");
        ;
        String hub = "@hub.lambdatest.com/wd/hub";

        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("browserName", "Chrome");
        caps.setCapability("version", "latest");
        caps.setCapability("build", "1800");
        caps.setCapability("name", m.getName() + this.getClass().getName());
        caps.setCapability("plugin", "git-testng");
        caps.setCapability("performance",false);
        caps.setCapability("network", true);
        caps.setCapability("network.full.har", false);
        caps.setCapability("console", false);
        caps.setCapability("video", true);
        caps.setCapability("autoAcceptAlerts", false);
        //caps.setCapability("selenium_version", "3.13.0");
        caps.setCapability("w3c", true);
        String[] customTags = {"bala"};
        HashMap<String, Object> ltOptions = new HashMap<String, Object>();

        ltOptions.put("tags", customTags);
        ltOptions.put("w3c", true);
        caps.setCapability("LT:Options", ltOptions);

//        caps.setCapability("accessibility", true);
//        caps.setCapability("accessibility.wcagVersion", "wcag21a");
//        caps.setCapability("accessibility.bestPractice", true);
//        caps.setCapability("accessibility.needsReview", true);
//        caps.setCapability("platformName", "android");
//        caps.setCapability("deviceName", "Galaxy S24 Ultra");
//        //caps.setCapability("deviceName", "Google Pixel 8 Pro GoogleAPI Emulator");
//        caps.setCapability("appiumVersion", "1.22.3");
//        caps.setCapability("platformVersion", "14");
//        caps.setCapability("chromeVersion", "134");
//        caps.setCapability("javascriptEnabled",true);
       // caps.setCapability("geoLocation","US");
       // caps.setCapability("isRealMobile", true);
//       // caps.setCapability("appiumDriverVersion", "3.9.6");

//        MutableCapabilities caps = new MutableCapabilities();
//        caps.setCapability("platformName", "Android");
//        caps.setCapability("browserName", "Chrome");
//        caps.setCapability("appium:deviceName", "Google Pixel 8 Pro GoogleAPI Emulator");
//        caps.setCapability("appium:platformVersion", "14.0");
//        caps.setCapability("appium:automationName", "UiAutomator2");
//        MutableCapabilities sauceOptions = new MutableCapabilities();
//        sauceOptions.setCapability("appiumVersion", "2.11.0");
//        sauceOptions.setCapability("username", System.getenv("SAUCE_USERNAME"));
//        sauceOptions.setCapability("accessKey", System.getenv("SAUCE_ACCESS_KEY"));
//        sauceOptions.setCapability("build", "<your build id>");
//        sauceOptions.setCapability("name", "<your test name>");
//        sauceOptions.setCapability("deviceOrientation", "PORTRAIT");
//        sauceOptions.setCapability("timeZone", "Los_Angeles");
//        caps.setCapability("sauce:options", sauceOptions);
//
//// Start the session
//        URL url = new URL("https://ondemand.us-west-1.saucelabs.com:443/wd/hub");
        //AndroidDriver driver = new AndroidDriver(url, caps);


//        String[] Tags = new String[] { "Feature", "Tag", "Moderate" };
//        caps.setCapability("tags", Tags);

        driver = new AppiumDriver<MobileElement>(new URL("http://" + username + ":" + authkey + hub), caps);
//        driver = new AppiumDriver<MobileElement>(url, caps);

    }


    @Test
    public void basicTest() throws InterruptedException {
        String spanText;
        System.out.println("Loading Url");

        driver.get("https://www.testmuai.com/");

        Thread.sleep(4000);

//        String[] elementTypes = {"input", "button", "a", "div", "span", "p", "h1", "h2", "h3"};
//
//        for (String tagName : elementTypes) {
//            List<WebElement> elements = driver.findElements(By.tagName(tagName));
//            System.out.println("\n=== " + tagName.toUpperCase() + " Elements ===");
//
//            for (int i = 0; i < elements.size(); i++) {
//                String xpath = "//" + tagName + "[" + (i + 1) + "]";
//                System.out.println("XPath: " + xpath);
//
//                // You can also get more specific attributes
//                WebElement element = elements.get(i);
//                if (element.getAttribute("id") != null && !element.getAttribute("id").isEmpty()) {
//                    System.out.println("Alternative XPath by ID: //" + tagName + "[@id='" + element.getAttribute("id") + "']");
//                }
//                if (element.getAttribute("class") != null && !element.getAttribute("class").isEmpty()) {
//                    System.out.println("Alternative XPath by Class: //" + tagName + "[@class='" + element.getAttribute("class") + "']");
//                }
//                System.out.println("---");
//            }
//        }
        // WebDriverWait wait = new WebDriverWait(driver,(4000));
        // WebElement continueBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(" //button[@id='truste-consent-button']")));

        // driver.executeScript("arguments[0].scrollIntoView(true);", continueBtn);
        // driver.executeScript("arguments[0].click();", continueBtn);
        // Thread.sleep(2000);
//        WebDriverWait wait = new WebDriverWait(driver, (4000));
//        WebElement continueBtn = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("truste-consent-button")));
//
//        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", continueBtn);
//        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", continueBtn);


//        SessionId sessionId = driver.getSessionId();
//        System.out.println("Session id: " + sessionId.toString());
//        String lambdaLink = "https://automation.lambdatest.com/test?sessionId=";
//        String testLink = lambdaLink + sessionId;
//        System.out.println(testLink);
//
//
//        System.out.println("Checking Box");
//        driver.findElement(By.name("li1")).click();
//
//        System.out.println("Checking Another Box");
//        driver.findElement(By.name("li2")).click();
//
//        System.out.println("Checking Box");
//        driver.findElement(By.name("li3")).click();
//
//        System.out.println("Checking Another Box");
//        driver.findElement(By.name("li4")).click();
//
//        driver.findElement(By.id("sampletodotext")).sendKeys(" List Item 6");
//        driver.findElement(By.id("addbutton")).click();
//
//        driver.findElement(By.id("sampletodotext")).sendKeys(" List Item 7");
//        driver.findElement(By.id("addbutton")).click();
//
//        driver.findElement(By.id("sampletodotext")).sendKeys(" List Item 8");
//        driver.findElement(By.id("addbutton")).click();
//
//        System.out.println("Checking Another Box");
//        driver.findElement(By.name("li1")).click();
//
//        System.out.println("Checking Another Box");
//        driver.findElement(By.name("li3")).click();
//
//        System.out.println("Checking Another Box");
//        driver.findElement(By.name("li7")).click();
//
//        System.out.println("Checking Another Box");
//        driver.findElement(By.name("li8")).click();
//
//        System.out.println("Entering Text");
//        driver.findElement(By.id("sampletodotext")).sendKeys("Get Taste of Lambda and Stick to It");
//
//        driver.findElement(By.id("addbutton")).click();
//
//        System.out.println("Checking Another Box");
//        driver.findElement(By.name("li9")).click();
//        driver.get("https://lambdatest.github.io/sample-todo-app/");
//
//        System.out.println("Checking Box");
//        driver.findElement(By.name("li1")).click();
//
//        System.out.println("Checking Another Box");
//        driver.findElement(By.name("li2")).click();
//
//        System.out.println("Checking Box");
//        driver.findElement(By.name("li3")).click();
//
//        System.out.println("Checking Another Box");
//        driver.findElement(By.name("li4")).click();
//
//        driver.findElement(By.id("sampletodotext")).sendKeys(" List Item 6");
//        driver.findElement(By.id("addbutton")).click();
//
//        driver.findElement(By.id("sampletodotext")).sendKeys(" List Item 7");
//        driver.findElement(By.id("addbutton")).click();
//
//        driver.findElement(By.id("sampletodotext")).sendKeys(" List Item 8");
//        driver.findElement(By.id("addbutton")).click();
//
//        System.out.println("Checking Another Box");
//        driver.findElement(By.name("li1")).click();
//
//        System.out.println("Checking Another Box");
//        driver.findElement(By.name("li3")).click();
//
//        System.out.println("Checking Another Box");
//        driver.findElement(By.name("li7")).click();
//
//        System.out.println("Checking Another Box");
//        driver.findElement(By.name("li8")).click();
//
//
//        System.out.println("Entering Text");
//        driver.findElement(By.id("sampletodotext")).sendKeys("Get Taste of Lambda and Stick to It");
//
//        driver.findElement(By.id("addbutton")).click();
//
//        System.out.println("Checking Another Box");
//        driver.findElement(By.name("li9")).click();
//        driver.get("https://lambdatest.github.io/sample-todo-app/");
//
//        System.out.println("Checking Box");
//        driver.findElement(By.name("li1")).click();
//
//        System.out.println("Checking Another Box");
//        driver.findElement(By.name("li2")).click();
//
//        System.out.println("Checking Box");
//        driver.findElement(By.name("li3")).click();
//
//        System.out.println("Checking Another Box");
//        driver.findElement(By.name("li4")).click();
//
//        driver.findElement(By.id("sampletodotext")).sendKeys(" List Item 6");
//        driver.findElement(By.id("addbutton")).click();
//
//        driver.findElement(By.id("sampletodotext")).sendKeys(" List Item 7");
//        driver.findElement(By.id("addbutton")).click();
//
//        driver.findElement(By.id("sampletodotext")).sendKeys(" List Item 8");
//        driver.findElement(By.id("addbutton")).click();
//
//        System.out.println("Checking Another Box");
//        driver.findElement(By.name("li1")).click();
//
//        System.out.println("Checking Another Box");
//        driver.findElement(By.name("li3")).click();
//
//        System.out.println("Checking Another Box");
//        driver.findElement(By.name("li7")).click();
//
//        System.out.println("Checking Another Box");
//        driver.findElement(By.name("li8")).click();
//
//        System.out.println("Entering Text");
//        driver.findElement(By.id("sampletodotext")).sendKeys("Get Taste of Lambda and Stick to It");
//
//        driver.findElement(By.id("addbutton")).click();
//
//        System.out.println("Checking Another Box");
//        driver.findElement(By.name("li9")).click();
//
//        driver.get("https://www.nike.com");

//        driver.executeScript("lambda:network=all");
//        // Let's also assert that the
//
//
//        spanText = driver.findElement    (By.xpath("/html/body/div/div/div/ul/li[9]/span")).getText();
//        Assert.assertEquals("Get Taste of Lambda and Stick to It", spanText);
//        Status = "passed";
//        Thread.sleep(150);
//
//        System.out.println("TestFinished");


    }

    @AfterMethod
    public void tearDown() throws InterruptedException {
//        driver.executeScript("lambda-status=" + Status);
        Thread.sleep(2000);
        driver.quit();
    }

}
