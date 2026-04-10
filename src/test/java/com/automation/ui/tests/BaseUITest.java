package com.automation.ui.tests;

import com.automation.config.BrowserManager;
import com.microsoft.playwright.Page;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * Base class for all UI tests.
 *
 * <p>Manages the Playwright browser lifecycle per test method via {@link BrowserManager},
 * providing a clean browser state for each test and supporting parallel execution
 * through thread-local isolation.</p>
 */
public abstract class BaseUITest {

    protected final Logger log = LoggerFactory.getLogger(getClass());

    /**
     * Launches a browser and creates a new page before each test method.
     */
    @BeforeMethod(alwaysRun = true)
    public void setUpBrowser() {
        log.debug("Initialising browser — thread: {}", Thread.currentThread().getName());
        BrowserManager.initBrowser();
    }

    /**
     * Returns the Playwright {@link Page} for the current thread.
     *
     * @return the active page instance
     */
    protected Page getPage() {
        return BrowserManager.getPage();
    }

    /**
     * Closes browser resources after each test method.
     */
    @AfterMethod(alwaysRun = true)
    public void tearDownBrowser() {
        log.debug("Cleaning up browser — thread: {}", Thread.currentThread().getName());
        BrowserManager.cleanup();
    }
}
