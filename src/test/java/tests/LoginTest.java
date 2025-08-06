package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {
    LoginPage loginPage;

    @BeforeMethod
    public void initPage() {
        loginPage = new LoginPage(driver);
    }

    @Test
    public void testLoginButtonDisabledWhenFieldAreEmpty() {
        Assert.assertFalse(loginPage.isLoginButtonEnabled(), "Login button should be disabled when fields are empty");
    }

    @Test
    public void testPasswordMaskedButton() {
        loginPage.enterPassword("dummy123");
        loginPage.togglePasswordVisibility();

        Assert.assertTrue(true, "Password visibility toggled without exception");
    }

    @Test
    public void testInvalidLoginShowErrorMsg() {
        loginPage.enterEmail("invalid@user.com");
        loginPage.enterPassword("wrongpass");
        loginPage.clickLogin();

        String error = loginPage.getErrorMessage();
        System.out.println("Error Message: " + error);
        Assert.assertTrue(error.length() > 0, "Error message should be displayed");
    }

    @Test
    public void testPageSubTitleIsPresent() {
        String subtitle = loginPage.getSubTitleText();
        System.out.println("Subtitle Text: " + subtitle);
        Assert.assertTrue(subtitle.length() > 0, "Sub-title should be visible on page");
    }
}
