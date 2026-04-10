package com.automation.bdd.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * TestNG entry-point for the Cucumber BDD suite.
 *
 * <p>Extends {@link AbstractTestNGCucumberTests}, which exposes each Cucumber
 * scenario as a TestNG data-driven test method. Overriding the {@code scenarios()}
 * data provider with {@code parallel = true} lets TestNG distribute scenarios
 * across the thread pool defined by {@code thread-count} in {@code testng.xml}.</p>
 *
 * <p>The default tag filter ({@code @ui or @api}) can be overridden at runtime:
 * <pre>{@code mvn test -Dcucumber.filter.tags="@ui"}</pre>
 * </p>
 */
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.automation.bdd",
        plugin = {
            "pretty",
            "html:target/cucumber-reports/cucumber.html",
            "json:target/cucumber-reports/cucumber.json"
        },
        tags = "@ui or @api"
)
public class CucumberTestNGRunner extends AbstractTestNGCucumberTests {

    /**
     * Provides all Cucumber scenarios as parallel test data so TestNG can
     * run them concurrently across threads.
     *
     * @return two-dimensional array of scenario wrapper objects
     */
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
