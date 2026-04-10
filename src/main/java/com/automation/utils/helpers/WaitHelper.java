package com.automation.utils.helpers;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Utility class providing common explicit wait operations for Playwright locators and pages.
 */
public class WaitHelper {

    private static final Logger log = LoggerFactory.getLogger(WaitHelper.class);
    private static final double DEFAULT_TIMEOUT_MS = 10_000;

    private WaitHelper() {}

    /**
     * Waits for the given locator to become visible using the default timeout.
     *
     * @param locator the Playwright locator to wait for
     */
    public static void waitForVisible(Locator locator) {
        log.debug("Waiting for element to be visible: {}", locator);
        locator.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(DEFAULT_TIMEOUT_MS));
    }

    /**
     * Waits for the given locator to become visible within a custom timeout.
     *
     * @param locator   the Playwright locator to wait for
     * @param timeoutMs maximum wait time in milliseconds
     */
    public static void waitForVisible(Locator locator, double timeoutMs) {
        log.debug("Waiting {}ms for element to be visible: {}", timeoutMs, locator);
        locator.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(timeoutMs));
    }

    /**
     * Waits for the given locator to become hidden or detached from the DOM.
     *
     * @param locator the Playwright locator to wait for
     */
    public static void waitForHidden(Locator locator) {
        log.debug("Waiting for element to be hidden: {}", locator);
        locator.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.HIDDEN)
                .setTimeout(DEFAULT_TIMEOUT_MS));
    }

    /**
     * Waits for the page URL to contain the given substring.
     *
     * @param page    the Playwright page instance
     * @param urlPart the substring expected to appear in the current URL
     */
    public static void waitForUrlContains(Page page, String urlPart) {
        log.debug("Waiting for URL to contain: {}", urlPart);
        page.waitForURL("**" + urlPart + "**",
                new Page.WaitForURLOptions().setTimeout(DEFAULT_TIMEOUT_MS));
    }
}
