package com.browserstack.pageobjects;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class Login {
    private final AppiumDriver driver;

    // Locators defined as class fields
    private final AppiumBy usernameFieldLocator = (AppiumBy) AppiumBy.accessibilityId("login-username-input");
    private final AppiumBy passwordFieldLocator = (AppiumBy) AppiumBy.accessibilityId("login-password-input");
    private final AppiumBy submitButtonLocator = (AppiumBy) AppiumBy.accessibilityId("login-submit-button");
    // Constructor to initialize the driver
    public Login(AppiumDriver driver) {
        this.driver = driver;
    }

    // Method to fill the form details
    public void doLogin(String username, String password) {
        driver.findElement(usernameFieldLocator).sendKeys(username);
        driver.findElement(passwordFieldLocator).sendKeys(password);
        driver.findElement(submitButtonLocator).click();
    }
}