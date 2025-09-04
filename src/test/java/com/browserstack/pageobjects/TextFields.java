package com.browserstack.pageobjects;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TextFields {
    private final AppiumDriver driver;
    private WebDriverWait wait;

    // Locators defined as class fields
    private final AppiumBy nameInputFieldLocator = (AppiumBy) AppiumBy.accessibilityId("textfields-name-input");
    private final AppiumBy emailInputFieldLocator = (AppiumBy) AppiumBy.accessibilityId("textfields-email-input");
    private final AppiumBy submitButtonLocator = (AppiumBy) AppiumBy.accessibilityId("textfields-submit-button");
    private final AppiumBy nameLabelLocator = (AppiumBy) AppiumBy.accessibilityId("submitted-name-information");
    private final AppiumBy emailLabelLocator = (AppiumBy) AppiumBy.accessibilityId("submitted-email-information");

    // Constructor to initialize the driver
    public TextFields(AppiumDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // Method to fill the form details
    public void fillFormDetails(String name, String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameInputFieldLocator)).sendKeys(name);
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailInputFieldLocator)).sendKeys(email);
        wait.until(ExpectedConditions.visibilityOfElementLocated(submitButtonLocator)).click();
    }

    public AppiumBy getNameLabelLocator() { return nameLabelLocator; }

    public AppiumBy getEmailLabelLocator() { return emailLabelLocator; }
}