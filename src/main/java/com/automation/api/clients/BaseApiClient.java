package com.automation.api.clients;

import com.automation.config.FrameworkConfig;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.options.RequestOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Base class for all API clients.
 *
 * <p>Wraps a Playwright {@link APIRequestContext} and provides typed HTTP helpers
 * (GET, POST, PUT, DELETE) with automatic JSON serialisation and deserialisation
 * via Jackson.</p>
 */
public abstract class BaseApiClient {

    protected final Logger log = LoggerFactory.getLogger(getClass());
    protected final APIRequestContext request;
    protected final String apiBaseUrl;
    protected final ObjectMapper objectMapper;

    /**
     * Constructs a {@code BaseApiClient} backed by the given request context.
     *
     * @param request the Playwright API request context to use for all calls
     */
    protected BaseApiClient(APIRequestContext request) {
        this.request = request;
        this.apiBaseUrl = FrameworkConfig.getInstance().getApiBaseUrl();
        this.objectMapper = new ObjectMapper();
    }

    /**
     * Performs an HTTP GET to the given relative path.
     *
     * @param path the path appended to the API base URL (e.g., {@code "/posts"})
     * @return the raw Playwright {@link APIResponse}
     */
    protected APIResponse get(String path) {
        log.debug("GET {}{}", apiBaseUrl, path);
        return request.get(apiBaseUrl + path);
    }

    /**
     * Performs an HTTP POST with a JSON-serialised body.
     *
     * @param path the path appended to the API base URL
     * @param body the request body object — serialised to JSON automatically
     * @return the raw Playwright {@link APIResponse}
     */
    protected APIResponse post(String path, Object body) {
        log.debug("POST {}{}", apiBaseUrl, path);
        return request.post(apiBaseUrl + path,
                RequestOptions.create()
                        .setData(toJson(body))
                        .setHeader("Content-Type", "application/json"));
    }

    /**
     * Performs an HTTP PUT with a JSON-serialised body.
     *
     * @param path the path appended to the API base URL
     * @param body the request body object — serialised to JSON automatically
     * @return the raw Playwright {@link APIResponse}
     */
    protected APIResponse put(String path, Object body) {
        log.debug("PUT {}{}", apiBaseUrl, path);
        return request.put(apiBaseUrl + path,
                RequestOptions.create()
                        .setData(toJson(body))
                        .setHeader("Content-Type", "application/json"));
    }

    /**
     * Performs an HTTP DELETE to the given relative path.
     *
     * @param path the path appended to the API base URL
     * @return the raw Playwright {@link APIResponse}
     */
    protected APIResponse delete(String path) {
        log.debug("DELETE {}{}", apiBaseUrl, path);
        return request.delete(apiBaseUrl + path);
    }

    /**
     * Deserialises the response body into an instance of the given class.
     *
     * @param response the Playwright API response
     * @param type     the target class to deserialise into
     * @param <T>      the target type
     * @return the deserialised object
     */
    protected <T> T parseResponse(APIResponse response, Class<T> type) {
        try {
            return objectMapper.readValue(response.body(), type);
        } catch (Exception e) {
            throw new RuntimeException(
                    "Failed to deserialise response to " + type.getSimpleName(), e);
        }
    }

    /**
     * Deserialises the response body into a complex generic type using a Jackson type reference.
     *
     * @param response the Playwright API response
     * @param typeRef  a Jackson {@link TypeReference} describing the generic target type
     * @param <T>      the target type
     * @return the deserialised object
     */
    protected <T> T parseResponse(APIResponse response, TypeReference<T> typeRef) {
        try {
            return objectMapper.readValue(response.body(), typeRef);
        } catch (Exception e) {
            throw new RuntimeException("Failed to deserialise response", e);
        }
    }

    private String toJson(Object body) {
        try {
            return objectMapper.writeValueAsString(body);
        } catch (Exception e) {
            throw new RuntimeException("Failed to serialise request body", e);
        }
    }
}
