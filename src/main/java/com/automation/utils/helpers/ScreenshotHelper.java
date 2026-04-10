package com.automation.utils.helpers;

import com.automation.config.BrowserManager;
import com.microsoft.playwright.Page;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Utility class for capturing Playwright page screenshots.
 *
 * <p>Screenshots are written to {@code target/screenshots/} with a timestamp suffix.</p>
 */
public class ScreenshotHelper {

    private static final Logger log = LoggerFactory.getLogger(ScreenshotHelper.class);
    private static final String SCREENSHOT_DIR = "target/screenshots/";
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

    private ScreenshotHelper() {}

    /**
     * Captures a full-page screenshot on test failure and saves it to {@code target/screenshots/}.
     *
     * @param testName the name of the failing test method used in the filename
     */
    public static void captureFailureScreenshot(String testName) {
        Page page = BrowserManager.getPage();
        if (page == null) {
            log.warn("No active page found — skipping screenshot for: {}", testName);
            return;
        }
        try {
            String fileName = SCREENSHOT_DIR + "FAIL_" + testName + "_"
                    + LocalDateTime.now().format(FORMATTER) + ".png";
            page.screenshot(new Page.ScreenshotOptions()
                    .setPath(Paths.get(fileName))
                    .setFullPage(true));
            log.info("Failure screenshot saved: {}", fileName);
        } catch (Exception e) {
            log.error("Could not capture failure screenshot for: {}", testName, e);
        }
    }

    /**
     * Captures a named full-page screenshot at any point during a test.
     *
     * @param name a descriptive name embedded in the screenshot filename
     */
    public static void capture(String name) {
        Page page = BrowserManager.getPage();
        if (page == null) {
            log.warn("No active page found — skipping screenshot: {}", name);
            return;
        }
        try {
            String fileName = SCREENSHOT_DIR + name + "_"
                    + LocalDateTime.now().format(FORMATTER) + ".png";
            page.screenshot(new Page.ScreenshotOptions()
                    .setPath(Paths.get(fileName))
                    .setFullPage(true));
            log.info("Screenshot saved: {}", fileName);
        } catch (Exception e) {
            log.error("Could not capture screenshot: {}", name, e);
        }
    }
}
