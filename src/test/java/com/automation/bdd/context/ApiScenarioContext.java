package com.automation.bdd.context;

import com.automation.api.clients.PostsApiClient;
import com.automation.api.models.Post;
import com.automation.config.FrameworkConfig;
import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.Playwright;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

/**
 * Scenario-scoped context object for API step definitions.
 *
 * <p>Holds the Playwright {@link Playwright} instance and {@link APIRequestContext}
 * for the current scenario, plus storage fields for passing response data between
 * step-definition methods (e.g. a retrieved {@link Post} or the last status code).</p>
 *
 * <p>PicoContainer creates one instance per scenario and injects it into any class
 * that declares it as a constructor parameter.</p>
 */
public class ApiScenarioContext {

    private static final Logger log = LoggerFactory.getLogger(ApiScenarioContext.class);

    private Playwright playwright;
    private APIRequestContext requestContext;
    private PostsApiClient postsClient;

    private List<Post> lastPostList;
    private Post lastPost;
    private int lastStatusCode;

    /**
     * Default no-arg constructor required by PicoContainer.
     */
    public ApiScenarioContext() {}

    /**
     * Initialises the Playwright API request context and the {@link PostsApiClient}.
     *
     * <p>Called from {@link com.automation.bdd.hooks.ApiHooks#beforeScenario} before
     * each {@code @api} scenario.</p>
     */
    public void init() {
        log.debug("Creating API request context — thread: {}", Thread.currentThread().getName());
        playwright = Playwright.create();
        requestContext = playwright.request().newContext(
                new APIRequest.NewContextOptions()
                        .setBaseURL(FrameworkConfig.getInstance().getApiBaseUrl()));
        postsClient = new PostsApiClient(requestContext);
    }

    /**
     * Disposes the Playwright API request context and closes the Playwright instance.
     *
     * <p>Called from {@link com.automation.bdd.hooks.ApiHooks#afterScenario} after
     * each {@code @api} scenario.</p>
     */
    public void dispose() {
        log.debug("Disposing API request context — thread: {}", Thread.currentThread().getName());
        if (requestContext != null) {
            requestContext.dispose();
        }
        if (playwright != null) {
            playwright.close();
        }
    }

    /**
     * Returns the {@link PostsApiClient} for use in step definitions.
     *
     * @return the posts API client
     */
    public PostsApiClient getPostsClient() {
        return postsClient;
    }

    /**
     * Stores the last retrieved list of posts.
     *
     * @param posts the list to store
     */
    public void setLastPostList(List<Post> posts) {
        this.lastPostList = posts;
    }

    /**
     * Returns the last retrieved list of posts.
     *
     * @return the stored post list
     */
    public List<Post> getLastPostList() {
        return lastPostList;
    }

    /**
     * Stores the last retrieved, created, or updated post.
     *
     * @param post the post to store
     */
    public void setLastPost(Post post) {
        this.lastPost = post;
    }

    /**
     * Returns the last retrieved, created, or updated post.
     *
     * @return the stored post
     */
    public Post getLastPost() {
        return lastPost;
    }

    /**
     * Stores the last observed HTTP status code.
     *
     * @param code the status code to store
     */
    public void setLastStatusCode(int code) {
        this.lastStatusCode = code;
    }

    /**
     * Returns the last observed HTTP status code.
     *
     * @return the stored status code
     */
    public int getLastStatusCode() {
        return lastStatusCode;
    }
}
