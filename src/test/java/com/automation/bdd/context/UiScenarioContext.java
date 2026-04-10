package com.automation.bdd.context;

import com.automation.ui.pages.CheckboxesPage;
import com.automation.ui.pages.DropdownPage;
import com.automation.ui.pages.LoginPage;
import com.automation.ui.pages.SecureAreaPage;

/**
 * Scenario-scoped context object for UI step definitions.
 *
 * <p>PicoContainer instantiates exactly one instance of this class per Cucumber
 * scenario and injects it into every step-definition class and hook class that
 * declares it as a constructor parameter.</p>
 *
 * <p>Page objects are created lazily on first access so that they are constructed
 * only after {@code BrowserManager.initBrowser()} has run in
 * {@link com.automation.bdd.hooks.UiHooks}. This is critical because page object
 * constructors call {@code BrowserManager.getPage()}, which requires the browser to
 * already be initialised on the current thread.</p>
 */
public class UiScenarioContext {

    private LoginPage loginPage;
    private SecureAreaPage secureAreaPage;
    private CheckboxesPage checkboxesPage;
    private DropdownPage dropdownPage;

    /**
     * Default no-arg constructor required by PicoContainer.
     */
    public UiScenarioContext() {}

    /**
     * Returns the {@link LoginPage}, creating it on first call.
     *
     * @return the login page object
     */
    public LoginPage getLoginPage() {
        if (loginPage == null) {
            loginPage = new LoginPage();
        }
        return loginPage;
    }

    /**
     * Returns the {@link SecureAreaPage}, creating it on first call.
     *
     * @return the secure area page object
     */
    public SecureAreaPage getSecureAreaPage() {
        if (secureAreaPage == null) {
            secureAreaPage = new SecureAreaPage();
        }
        return secureAreaPage;
    }

    /**
     * Returns the {@link CheckboxesPage}, creating it on first call.
     *
     * @return the checkboxes page object
     */
    public CheckboxesPage getCheckboxesPage() {
        if (checkboxesPage == null) {
            checkboxesPage = new CheckboxesPage();
        }
        return checkboxesPage;
    }

    /**
     * Returns the {@link DropdownPage}, creating it on first call.
     *
     * @return the dropdown page object
     */
    public DropdownPage getDropdownPage() {
        if (dropdownPage == null) {
            dropdownPage = new DropdownPage();
        }
        return dropdownPage;
    }
}
