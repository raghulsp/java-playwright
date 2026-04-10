package com.automation.ui.tests;

import com.automation.ui.pages.LoginPage;
import com.automation.ui.pages.SecureAreaPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * UI tests for the Login page on the-internet.herokuapp.com.
 */
public class LoginTest extends BaseUITest {

    @Test(groups = "ui", description = "Valid credentials should navigate to the secure area")
    public void testSuccessfulLogin() {
        LoginPage loginPage = new LoginPage();
        loginPage.open();
        loginPage.login("tomsmith", "SuperSecretPassword!");

        SecureAreaPage secureAreaPage = new SecureAreaPage();
        Assert.assertTrue(secureAreaPage.isLoggedIn(),
                "Logout button should be visible after successful login");
        Assert.assertTrue(secureAreaPage.getFlashMessage().contains("You logged into a secure area!"),
                "Success flash message should be displayed");
    }

    @Test(groups = "ui", description = "Invalid password should show an error flash message")
    public void testLoginWithInvalidPassword() {
        LoginPage loginPage = new LoginPage();
        loginPage.open();
        loginPage.login("tomsmith", "wrongpassword");

        Assert.assertTrue(loginPage.isFlashMessageVisible(),
                "Flash message should be visible on failed login");
        Assert.assertTrue(loginPage.getFlashMessage().contains("Your password is invalid!"),
                "Flash message should indicate an invalid password");
    }

    @Test(groups = "ui", description = "Invalid username should show an error flash message")
    public void testLoginWithInvalidUsername() {
        LoginPage loginPage = new LoginPage();
        loginPage.open();
        loginPage.login("invaliduser", "SuperSecretPassword!");

        Assert.assertTrue(loginPage.isFlashMessageVisible(),
                "Flash message should be visible on failed login");
        Assert.assertTrue(loginPage.getFlashMessage().contains("Your username is invalid!"),
                "Flash message should indicate an invalid username");
    }

    @Test(groups = "ui", description = "Logout from the secure area should return to the login page")
    public void testLogout() {
        LoginPage loginPage = new LoginPage();
        loginPage.open();
        loginPage.login("tomsmith", "SuperSecretPassword!");

        SecureAreaPage secureAreaPage = new SecureAreaPage();
        secureAreaPage.logout();

        Assert.assertTrue(loginPage.isFlashMessageVisible(),
                "Flash message should appear after logout");
        Assert.assertTrue(loginPage.getFlashMessage().contains("You logged out of the secure area!"),
                "Logout confirmation message should be displayed");
    }
}
