package com.automation.ui.pages;

import com.automation.config.BrowserManager;
import com.automation.config.FrameworkConfig;
import com.automation.utils.helpers.WaitHelper;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Base class for all page objects.
 *
 * <p>Retrieves the thread-local {@link Page} from {@link BrowserManager} and exposes
 * common navigation and interaction helpers used across all page objects.</p>
 */
public abstract class BasePage {

    protected final Logger log = LoggerFactory.getLogger(getClass());
    protected final Page page;
    protected final String baseUrl;

    /**
     * Constructs a {@code BasePage} using the current thread's Playwright page.
     */
    protected BasePage() {
        this.page = BrowserManager.getPage();
        this.baseUrl = FrameworkConfig.getInstance().getBaseUrl();
    }

    /**
     * Navigates to a path relative to the configured base URL.
     *
     * @param path the relative URL path (e.g., {@code "/login"})
     */
    public void navigateTo(String path) {
        String url = baseUrl + path;
        log.debug("Navigating to: {}", url);
        page.navigate(url);
    }

    /**
     * Returns the current page title.
     *
     * @return the document title string
     */
    public String getTitle() {
        return page.title();
    }

    /**
     * Returns the current page URL.
     *
     * @return the current URL string
     */
    public String getCurrentUrl() {
        return page.url();
    }

    /**
     * Waits for the locator to be visible, then clicks it.
     *
     * @param locator the element to click
     */
    protected void click(Locator locator) {
        WaitHelper.waitForVisible(locator);
        log.debug("Clicking: {}", locator);
        locator.click();
    }

    /**
     * Waits for the locator to be visible, clears it, and types the given value.
     *
     * @param locator the input element
     * @param value   the text to enter
     */
    protected void fill(Locator locator, String value) {
        WaitHelper.waitForVisible(locator);
        log.debug("Filling element with value: {}", value);
        locator.fill(value);
    }

    /**
     * Waits for the locator to be visible and returns its trimmed text content.
     *
     * @param locator the element to read
     * @return trimmed text content of the element
     */
    protected String getText(Locator locator) {
        WaitHelper.waitForVisible(locator);
        return locator.textContent().trim();
    }
}
