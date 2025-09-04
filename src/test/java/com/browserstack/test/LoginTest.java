package com.browserstack.test;

import io.appium.java_client.AppiumBy;
import org.testng.Assert;
import org.testng.annotations.Test;


public class LoginTest extends BaseTest{

    @Test
    public void betterSimpleTest() {
        try {
            // Click on the Login button
            home.goToLoginPage();

            login.doLogin("admin", "admin123");

            Thread.sleep(5000);

            // Verify that the user is logged in
            Assert.assertTrue(driver.findElement(AppiumBy.accessibilityId("Logout")).isDisplayed());
        } catch (Exception e) {
            // Log the exception for debugging purposes
            System.err.println("An error occurred during the test: " + e.getMessage());
            Assert.fail("Test failed due to an exception: " + e.getMessage());
        }
    }
}
