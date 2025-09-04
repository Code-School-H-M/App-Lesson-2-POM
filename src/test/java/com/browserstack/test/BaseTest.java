package com.browserstack.test;

import com.browserstack.pageobjects.Home;
import com.browserstack.pageobjects.Login;
import com.browserstack.pageobjects.TextFields;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.net.URL;
import java.time.Duration;
import java.util.HashMap;

public class BaseTest {
    public AppiumDriver driver;
    public Login login;
    public Home home;
    public TextFields textFields;
    public WebDriverWait wait;

    @BeforeMethod(alwaysRun = true)
    public void setUp() throws Exception {
        MutableCapabilities capabilities = new MutableCapabilities();
        HashMap<String, String> bstackOptions = new HashMap<>();
        bstackOptions.putIfAbsent("source", "testng-java:sample-sdk:v1.0");
        capabilities.setCapability("bstack:options", bstackOptions);



        driver = new AppiumDriver(new URL("https://hub.browserstack.com/wd/hub"), capabilities);
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        home = new Home(driver);
        login = new Login(driver);
        textFields = new TextFields(driver, wait);
    }


    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
