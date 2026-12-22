package com.lambdatest;

import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URL;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class LambdaTestBase {
    protected RemoteWebDriver driver;
    protected String Status = "failed";

    @BeforeMethod
    @Parameters({"browser", "version", "platform", "build"})
    public void setup(@Optional("Chrome") String browser,
                      @Optional("latest") String version,
                      @Optional("Windows 10") String platform,
                      @Optional("TestNG With Java") String build,
                      Method m, ITestContext ctx) throws MalformedURLException {
        Status = "failed"; // reset per test method, or a previous pass leaks into the next session
        String username = System.getenv("LT_USERNAME") == null ? "Your LT Username" : System.getenv("LT_USERNAME");
        String authkey = System.getenv("LT_ACCESS_KEY") == null ? "Your LT AccessKey" : System.getenv("LT_ACCESS_KEY");
        String hub = "@hub.lambdatest.com/wd/hub";

        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("browserName", browser);
        caps.setCapability("version", version);
        caps.setCapability("platform", platform);
        caps.setCapability("build", build);
        caps.setCapability("name", m.getName() + " - " + this.getClass().getSimpleName() + " - " + browser);
        caps.setCapability("w3c", true);
        caps.setCapability("smartUI.project", "agent-skills-demo");
        
        // Debugging / Tracing capabilities
        caps.setCapability("network", true);
        caps.setCapability("console", true);
        caps.setCapability("video", true);
        caps.setCapability("visual", true);
        caps.setCapability("performance", true);
        caps.setCapability("network.full.har", true);
        
        // Tagging the build
        String[] tags = new String[] { "release-1.8.2", "parallel", "testng" };
        caps.setCapability("tags", tags);

        driver = new RemoteWebDriver(new URL("https://" + username + ":" + authkey + hub), caps);
        System.out.println("Session ID: " + driver.getSessionId());
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.executeScript("lambda-status=" + Status);
            driver.quit();
        }
    }
}
