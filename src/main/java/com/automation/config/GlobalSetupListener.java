package com.automation.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * Global TestNG listener that handles suite-level logging and captures
 * screenshots on test failure.
 *
 * <p>Registered in {@code testng.xml} so it applies to the entire test suite.</p>
 */
public class GlobalSetupListener implements ITestListener {

    private static final Logger log = LoggerFactory.getLogger(GlobalSetupListener.class);

    /**
     * Called when the test suite starts.
     *
     * @param context the TestNG test context
     */
    @Override
    public void onStart(ITestContext context) {
        log.info("=== Suite started: {} ===", context.getName());
    }

    /**
     * Called when the test suite finishes.
     *
     * @param context the TestNG test context with result counts
     */
    @Override
    public void onFinish(ITestContext context) {
        log.info("=== Suite finished: {} | Passed: {} | Failed: {} | Skipped: {} ===",
                context.getName(),
                context.getPassedTests().size(),
                context.getFailedTests().size(),
                context.getSkippedTests().size());
    }

    /**
     * Called when an individual test method starts.
     *
     * @param result the test result object
     */
    @Override
    public void onTestStart(ITestResult result) {
        log.info("[START] {}.{}",
                result.getTestClass().getRealClass().getSimpleName(),
                result.getMethod().getMethodName());
    }

    /**
     * Called when an individual test method passes.
     *
     * @param result the test result object
     */
    @Override
    public void onTestSuccess(ITestResult result) {
        log.info("[PASS]  {}.{}",
                result.getTestClass().getRealClass().getSimpleName(),
                result.getMethod().getMethodName());
    }

    /**
     * Called when an individual test method fails; logs the failure details.
     *
     * <p>Screenshot capture is handled by the Cucumber {@code @After} hook in
     * {@code com.automation.bdd.hooks.UiHooks} using the scenario name.</p>
     *
     * @param result the test result object containing the failure cause
     */
    @Override
    public void onTestFailure(ITestResult result) {
        log.error("[FAIL]  {}.{} — {}",
                result.getTestClass().getRealClass().getSimpleName(),
                result.getMethod().getMethodName(),
                result.getThrowable() != null ? result.getThrowable().getMessage() : "unknown");
    }

    /**
     * Called when an individual test method is skipped.
     *
     * @param result the test result object
     */
    @Override
    public void onTestSkipped(ITestResult result) {
        log.warn("[SKIP]  {}.{}",
                result.getTestClass().getRealClass().getSimpleName(),
                result.getMethod().getMethodName());
    }
}
