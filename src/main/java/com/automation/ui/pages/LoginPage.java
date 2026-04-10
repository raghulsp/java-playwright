package com.automation.ui.pages;

import com.microsoft.playwright.Locator;

/**
 * Page object for the Login page at {@code /login} on the-internet.herokuapp.com.
 */
public class LoginPage extends BasePage {

    private final Locator usernameInput;
    private final Locator passwordInput;
    private final Locator loginButton;
    private final Locator flashMessage;

    /**
     * Constructs the {@code LoginPage} and initialises all locators.
     */
    public LoginPage() {
        super();
        this.usernameInput = page.locator("#username");
        this.passwordInput = page.locator("#password");
        this.loginButton = page.locator("button[type='submit']");
        this.flashMessage = page.locator("#flash");
    }

    /**
     * Navigates to the login page.
     */
    public void open() {
        navigateTo("/login");
    }

    /**
     * Enters a value into the username field.
     *
     * @param username the username to enter
     */
    public void enterUsername(String username) {
        fill(usernameInput, username);
    }

    /**
     * Enters a value into the password field.
     *
     * @param password the password to enter
     */
    public void enterPassword(String password) {
        fill(passwordInput, password);
    }

    /**
     * Clicks the login submit button.
     */
    public void clickLogin() {
        click(loginButton);
    }

    /**
     * Performs a complete login with the given credentials.
     *
     * @param username the username
     * @param password the password
     */
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    /**
     * Returns the flash message text displayed after a login attempt.
     *
     * @return the flash message string
     */
    public String getFlashMessage() {
        return getText(flashMessage);
    }

    /**
     * Returns whether a flash message is currently visible on the page.
     *
     * @return {@code true} if the flash element is visible
     */
    public boolean isFlashMessageVisible() {
        return flashMessage.isVisible();
    }
}
