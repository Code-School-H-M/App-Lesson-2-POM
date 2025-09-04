package com.browserstack.pageobjects;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class Home {
    private final AppiumDriver driver;

    // Locators defined as class fields
    private final AppiumBy loginButtonLocator = (AppiumBy) AppiumBy.accessibilityId("home-button-login");
    private final AppiumBy textFieldsButtonLocator = (AppiumBy) AppiumBy.accessibilityId("home-button-textfields");
    private final AppiumBy alertButtonLocator = (AppiumBy) AppiumBy.accessibilityId("home-button-alerts");

    public Home(AppiumDriver driver) {
        this.driver = driver;
    }

    // Method to fill the form details
    public void goToLoginPage() {
        driver.findElement(loginButtonLocator).click();
    }

    public void goToTextFieldsPage() {
        driver.findElement(textFieldsButtonLocator).click();
    }

    public void goToAlertsPage() {
        driver.findElement(alertButtonLocator).click();
    }
}