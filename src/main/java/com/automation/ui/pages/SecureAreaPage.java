package com.automation.ui.pages;

import com.microsoft.playwright.Locator;

/**
 * Page object for the Secure Area page at {@code /secure}.
 * This page is only accessible after a successful login.
 */
public class SecureAreaPage extends BasePage {

    private final Locator heading;
    private final Locator logoutButton;
    private final Locator flashMessage;

    /**
     * Constructs the {@code SecureAreaPage} and initialises all locators.
     */
    public SecureAreaPage() {
        super();
        this.heading = page.locator("h2");
        this.logoutButton = page.locator("a.button[href='/logout']");
        this.flashMessage = page.locator("#flash");
    }

    /**
     * Returns the heading text on the secure area page.
     *
     * @return the page heading string
     */
    public String getHeading() {
        return getText(heading);
    }

    /**
     * Clicks the logout button.
     */
    public void logout() {
        click(logoutButton);
    }

    /**
     * Returns the flash message text shown after login or logout.
     *
     * @return the flash message string
     */
    public String getFlashMessage() {
        return getText(flashMessage);
    }

    /**
     * Returns {@code true} if the logout button is visible, indicating an authenticated session.
     *
     * @return whether the user is currently logged in
     */
    public boolean isLoggedIn() {
        return logoutButton.isVisible();
    }
}
