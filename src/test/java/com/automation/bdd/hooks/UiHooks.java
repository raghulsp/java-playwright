package com.automation.bdd.hooks;

import com.automation.bdd.context.UiScenarioContext;
import com.automation.config.BrowserManager;
import com.automation.utils.helpers.ScreenshotHelper;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Cucumber lifecycle hooks for UI scenarios (tagged {@code @ui}).
 *
 * <p>Manages the Playwright browser lifecycle per scenario via
 * {@link BrowserManager} and captures a full-page screenshot on failure
 * using the scenario name as the file identifier.</p>
 *
 * <p>Note on {@code @After} ordering: Cucumber runs {@code @After} hooks in
 * <em>descending</em> order (highest {@code order} value first). Therefore
 * {@code afterScenarioScreenshot} (order 20) fires before
 * {@code afterScenarioCleanup} (order 10), ensuring the page is still alive
 * when the screenshot is taken.</p>
 */
public class UiHooks {

    private static final Logger log = LoggerFactory.getLogger(UiHooks.class);

    private final UiScenarioContext ctx;

    /**
     * Constructor-injected by PicoContainer.
     *
     * @param ctx the scenario-scoped UI context
     */
    public UiHooks(UiScenarioContext ctx) {
        this.ctx = ctx;
    }

    /**
     * Initialises a fresh browser before each UI scenario.
     *
     * @param scenario the current Cucumber scenario
     */
    @Before(value = "@ui", order = 10)
    public void beforeScenario(Scenario scenario) {
        log.debug("[BEFORE @ui] Scenario: \"{}\" — thread: {}",
                scenario.getName(), Thread.currentThread().getName());
        BrowserManager.initBrowser();
    }

    /**
     * Captures a full-page screenshot when a UI scenario fails.
     *
     * <p>Runs before {@link #afterScenarioCleanup} (order 20 &gt; order 10) so
     * that the browser is still open at capture time.</p>
     *
     * @param scenario the current Cucumber scenario; checked for failure status
     */
    @After(value = "@ui", order = 20)
    public void afterScenarioScreenshot(Scenario scenario) {
        if (scenario.isFailed()) {
            log.warn("[FAIL @ui] Capturing screenshot for scenario: \"{}\"", scenario.getName());
            ScreenshotHelper.captureFailureScreenshot(scenario.getName());
        }
    }

    /**
     * Closes the browser and cleans up all Playwright resources after each UI scenario.
     *
     * @param scenario the current Cucumber scenario
     */
    @After(value = "@ui", order = 10)
    public void afterScenarioCleanup(Scenario scenario) {
        log.debug("[AFTER @ui] Scenario: \"{}\" — thread: {}",
                scenario.getName(), Thread.currentThread().getName());
        BrowserManager.cleanup();
    }
}
