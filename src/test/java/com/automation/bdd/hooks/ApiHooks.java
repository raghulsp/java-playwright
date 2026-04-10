package com.automation.bdd.hooks;

import com.automation.bdd.context.ApiScenarioContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Cucumber lifecycle hooks for API scenarios (tagged {@code @api}).
 *
 * <p>Creates and disposes the Playwright {@code APIRequestContext} for each scenario
 * via {@link ApiScenarioContext}, mirroring the per-method setup that
 * {@code BaseApiTest} performed with TestNG {@code @BeforeMethod} / {@code @AfterMethod}.</p>
 */
public class ApiHooks {

    private static final Logger log = LoggerFactory.getLogger(ApiHooks.class);

    private final ApiScenarioContext ctx;

    /**
     * Constructor-injected by PicoContainer.
     *
     * @param ctx the scenario-scoped API context
     */
    public ApiHooks(ApiScenarioContext ctx) {
        this.ctx = ctx;
    }

    /**
     * Initialises the Playwright API request context before each API scenario.
     *
     * @param scenario the current Cucumber scenario
     */
    @Before(value = "@api", order = 10)
    public void beforeScenario(Scenario scenario) {
        log.debug("[BEFORE @api] Scenario: \"{}\" — thread: {}",
                scenario.getName(), Thread.currentThread().getName());
        ctx.init();
    }

    /**
     * Disposes the Playwright API request context after each API scenario.
     *
     * @param scenario the current Cucumber scenario
     */
    @After(value = "@api", order = 10)
    public void afterScenario(Scenario scenario) {
        log.debug("[AFTER @api] Scenario: \"{}\" — thread: {}",
                scenario.getName(), Thread.currentThread().getName());
        ctx.dispose();
    }
}
