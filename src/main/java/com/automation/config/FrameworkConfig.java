package com.automation.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Singleton configuration loader for the Playwright Java framework.
 *
 * <p>Reads the {@code ENV} system property (defaults to {@code dev}) and loads
 * the matching {@code .properties} file from {@code src/main/resources/config/}.
 * Use {@link #getInstance()} to obtain the shared instance.</p>
 */
public class FrameworkConfig {

    private static volatile FrameworkConfig instance;
    private final Properties properties = new Properties();

    private FrameworkConfig() {
        String env = System.getProperty("ENV", "dev");
        String configFile = "config/" + env + ".properties";
        try (InputStream is = getClass().getClassLoader().getResourceAsStream(configFile)) {
            if (is == null) {
                throw new RuntimeException("Config file not found on classpath: " + configFile);
            }
            properties.load(is);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config file: " + configFile, e);
        }
    }

    /**
     * Returns the singleton instance of {@code FrameworkConfig}.
     *
     * @return the shared {@code FrameworkConfig} instance
     */
    public static FrameworkConfig getInstance() {
        if (instance == null) {
            synchronized (FrameworkConfig.class) {
                if (instance == null) {
                    instance = new FrameworkConfig();
                }
            }
        }
        return instance;
    }

    /**
     * Returns the base URL for UI tests.
     *
     * @return the {@code BASE_URL} property value
     */
    public String getBaseUrl() {
        return properties.getProperty("BASE_URL");
    }

    /**
     * Returns the base URL for API tests.
     *
     * @return the {@code API_BASE_URL} property value
     */
    public String getApiBaseUrl() {
        return properties.getProperty("API_BASE_URL");
    }

    /**
     * Returns the API username.
     *
     * @return the {@code API_USERNAME} property value
     */
    public String getApiUsername() {
        return properties.getProperty("API_USERNAME");
    }

    /**
     * Returns the API password.
     *
     * @return the {@code API_PASSWORD} property value
     */
    public String getApiPassword() {
        return properties.getProperty("API_PASSWORD");
    }

    /**
     * Returns the authentication token.
     *
     * @return the {@code AUTH_TOKEN} property value
     */
    public String getAuthToken() {
        return properties.getProperty("AUTH_TOKEN");
    }

    /**
     * Returns the browser type to use (e.g., {@code chromium}, {@code firefox}, {@code webkit}).
     *
     * @return the {@code BROWSER} property value
     */
    public String getBrowser() {
        return properties.getProperty("BROWSER");
    }

    /**
     * Returns whether the browser should run in headless mode.
     *
     * @return {@code true} if {@code HEADLESS} property is {@code "true"}, {@code false} otherwise
     */
    public boolean isHeadless() {
        return Boolean.parseBoolean(properties.getProperty("HEADLESS", "true"));
    }
}
