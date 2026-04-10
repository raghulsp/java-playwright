package com.automation.utils.auth;

import com.automation.config.FrameworkConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Base64;

/**
 * Utility class for generating HTTP authentication header values.
 */
public class AuthHelper {

    private static final Logger log = LoggerFactory.getLogger(AuthHelper.class);

    private AuthHelper() {}

    /**
     * Returns a Bearer token authorization header value sourced from {@link FrameworkConfig}.
     *
     * @return the string {@code "Bearer <token>"}
     */
    public static String getBearerAuthHeader() {
        log.debug("Building Bearer auth header");
        return "Bearer " + FrameworkConfig.getInstance().getAuthToken();
    }

    /**
     * Generates a Basic auth header from the configured API username and password.
     *
     * @return the string {@code "Basic <base64-encoded credentials>"}
     */
    public static String getBasicAuthHeader() {
        FrameworkConfig config = FrameworkConfig.getInstance();
        log.debug("Building Basic auth header for user: {}", config.getApiUsername());
        return buildBasicHeader(config.getApiUsername(), config.getApiPassword());
    }

    /**
     * Generates a Basic auth header from explicit credentials.
     *
     * @param username the username
     * @param password the password
     * @return the string {@code "Basic <base64-encoded credentials>"}
     */
    public static String getBasicAuthHeader(String username, String password) {
        return buildBasicHeader(username, password);
    }

    private static String buildBasicHeader(String username, String password) {
        String encoded = Base64.getEncoder()
                .encodeToString((username + ":" + password).getBytes());
        return "Basic " + encoded;
    }
}
