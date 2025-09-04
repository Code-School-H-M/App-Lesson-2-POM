package com.browserstack.test;

import org.testng.Assert;
import org.testng.annotations.Test;


public class TextFieldsTest extends BaseTest {
    public String name = "Guest User";
    public String emailAddress = "guest@garycorp.com";

    @Test
    public void textFieldsTest() {
        try {
            // Click on the Text Fields button
            home.goToTextFieldsPage();

            textFields.fillFormDetails(name, emailAddress);

            Thread.sleep(5000);

            // Verify that the information entered is displayed correctly
            Assert.assertTrue(driver.findElement(textFields.getNameLabelLocator()).getText().contains(name));
            Assert.assertTrue(driver.findElement(textFields.getEmailLabelLocator()).getText().contains(emailAddress));
        } catch (Exception e) {
            // Log the exception for debugging purposes
            System.err.println("An error occurred during the test: " + e.getMessage());
            Assert.fail("Test failed due to an exception: " + e.getMessage());
        }
    }
}
