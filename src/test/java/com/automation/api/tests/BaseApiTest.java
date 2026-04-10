package com.automation.api.tests;

import com.automation.config.FrameworkConfig;
import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.Playwright;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * Base class for all API tests.
 *
 * <p>Creates a fresh Playwright {@link APIRequestContext} before each test method
 * and disposes it afterwards, ensuring thread-safe parallel execution.</p>
 */
public abstract class BaseApiTest {

    protected final Logger log = LoggerFactory.getLogger(getClass());
    protected APIRequestContext requestContext;
    private Playwright playwright;

    /**
     * Creates the Playwright API request context before each test method.
     */
    @BeforeMethod(alwaysRun = true)
    public void setUpApiContext() {
        log.debug("Creating API request context — thread: {}", Thread.currentThread().getName());
        playwright = Playwright.create();
        requestContext = playwright.request().newContext(
                new APIRequest.NewContextOptions()
                        .setBaseURL(FrameworkConfig.getInstance().getApiBaseUrl()));
    }

    /**
     * Disposes the API request context and Playwright after each test method.
     */
    @AfterMethod(alwaysRun = true)
    public void tearDownApiContext() {
        log.debug("Disposing API request context — thread: {}", Thread.currentThread().getName());
        if (requestContext != null) {
            requestContext.dispose();
        }
        if (playwright != null) {
            playwright.close();
        }
    }
}
