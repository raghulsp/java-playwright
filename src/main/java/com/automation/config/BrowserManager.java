package com.automation.config;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Thread-safe manager for Playwright browser lifecycle.
 *
 * <p>Uses {@link ThreadLocal} storage so that each thread in a parallel test run
 * has its own isolated Playwright, Browser, BrowserContext, and Page instance.</p>
 */
public class BrowserManager {

    private static final Logger log = LoggerFactory.getLogger(BrowserManager.class);

    private static final ThreadLocal<Playwright> playwrightHolder = new ThreadLocal<>();
    private static final ThreadLocal<Browser> browserHolder = new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> contextHolder = new ThreadLocal<>();
    private static final ThreadLocal<Page> pageHolder = new ThreadLocal<>();

    private BrowserManager() {}

    /**
     * Initialises a Playwright browser instance for the current thread.
     * Browser type and headless mode are sourced from {@link FrameworkConfig}.
     */
    public static void initBrowser() {
        FrameworkConfig config = FrameworkConfig.getInstance();

        Playwright playwright = Playwright.create();
        playwrightHolder.set(playwright);

        BrowserType.LaunchOptions options = new BrowserType.LaunchOptions()
                .setHeadless(config.isHeadless());

        Browser browser;
        switch (config.getBrowser().toLowerCase()) {
            case "firefox":
                browser = playwright.firefox().launch(options);
                break;
            case "webkit":
                browser = playwright.webkit().launch(options);
                break;
            default:
                browser = playwright.chromium().launch(options);
        }
        browserHolder.set(browser);

        BrowserContext context = browser.newContext(
                new Browser.NewContextOptions().setViewportSize(1920, 1080));
        contextHolder.set(context);

        Page page = context.newPage();
        pageHolder.set(page);

        log.debug("Browser initialised: {} headless={} thread={}",
                config.getBrowser(), config.isHeadless(), Thread.currentThread().getName());
    }

    /**
     * Returns the {@link Page} associated with the current thread.
     *
     * @return the current thread's Playwright page, or {@code null} if not initialised
     */
    public static Page getPage() {
        return pageHolder.get();
    }

    /**
     * Returns the {@link BrowserContext} associated with the current thread.
     *
     * @return the current thread's browser context
     */
    public static BrowserContext getContext() {
        return contextHolder.get();
    }

    /**
     * Closes all Playwright resources for the current thread and removes the ThreadLocal values.
     */
    public static void cleanup() {
        try {
            Page page = pageHolder.get();
            if (page != null) {
                page.close();
                pageHolder.remove();
            }
            BrowserContext context = contextHolder.get();
            if (context != null) {
                context.close();
                contextHolder.remove();
            }
            Browser browser = browserHolder.get();
            if (browser != null) {
                browser.close();
                browserHolder.remove();
            }
            Playwright playwright = playwrightHolder.get();
            if (playwright != null) {
                playwright.close();
                playwrightHolder.remove();
            }
            log.debug("Browser resources cleaned up for thread: {}", Thread.currentThread().getName());
        } catch (Exception e) {
            log.error("Error during browser cleanup", e);
        }
    }
}
