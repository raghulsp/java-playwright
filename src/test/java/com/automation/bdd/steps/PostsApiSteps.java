package com.automation.bdd.steps;

import com.automation.api.models.Post;
import com.automation.bdd.context.ApiScenarioContext;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.List;

/**
 * Step definitions for the Posts API feature.
 *
 * <p>All API calls are delegated to {@link com.automation.api.clients.PostsApiClient}
 * accessed through {@link ApiScenarioContext}. Results are stored back on the context
 * so that subsequent assertion steps can consume them without additional HTTP calls.</p>
 */
public class PostsApiSteps {

    private final ApiScenarioContext ctx;

    /**
     * Constructor-injected by PicoContainer.
     *
     * @param ctx the scenario-scoped API context
     */
    public PostsApiSteps(ApiScenarioContext ctx) {
        this.ctx = ctx;
    }

    /**
     * Calls GET /posts and stores the full post list in the context.
     */
    @When("the client requests all posts")
    public void theClientRequestsAllPosts() {
        ctx.setLastPostList(ctx.getPostsClient().getAllPosts());
    }

    /**
     * Asserts the stored post list size equals the expected count.
     *
     * @param expectedCount the expected number of posts
     */
    @Then("the response contains {int} posts")
    public void theResponseContainsPosts(int expectedCount) {
        Assert.assertEquals(ctx.getLastPostList().size(), expectedCount,
                "Post list size mismatch");
    }

    /**
     * Calls GET /posts/{id} and stores the returned post in the context.
     *
     * @param id the post ID to retrieve
     */
    @When("the client requests post with id {int}")
    public void theClientRequestsPostById(int id) {
        ctx.setLastPost(ctx.getPostsClient().getPostById(id));
    }

    /**
     * Asserts the stored post has the expected ID.
     *
     * @param expectedId the expected post ID
     */
    @Then("the post id is {int}")
    public void thePostIdIs(int expectedId) {
        Assert.assertEquals(ctx.getLastPost().getId(), expectedId, "Post ID mismatch");
    }

    /**
     * Calls GET /posts/{id} for its HTTP status code only and stores the result.
     *
     * @param id the post ID to query
     */
    @When("the client requests the status code for post {int}")
    public void theClientRequestsStatusCodeForPost(int id) {
        ctx.setLastStatusCode(ctx.getPostsClient().getStatusForPost(id));
    }

    /**
     * Asserts the stored HTTP status code matches the expected value.
     *
     * @param expectedCode expected HTTP status code
     */
    @Then("the status code is {int}")
    public void theStatusCodeIs(int expectedCode) {
        Assert.assertEquals(ctx.getLastStatusCode(), expectedCode, "HTTP status code mismatch");
    }

    /**
     * Calls POST /posts with the given data and stores the created post.
     *
     * @param userId the userId for the new post
     * @param title  the title for the new post
     * @param body   the body text for the new post
     */
    @When("the client creates a post with userId {int}, title {string} and body {string}")
    public void theClientCreatesAPost(int userId, String title, String body) {
        ctx.setLastPost(ctx.getPostsClient().createPost(new Post(userId, title, body)));
    }

    /**
     * Asserts the stored (created) post title matches.
     *
     * @param expectedTitle expected title string
     */
    @Then("the created post title is {string}")
    public void theCreatedPostTitleIs(String expectedTitle) {
        Assert.assertEquals(ctx.getLastPost().getTitle(), expectedTitle,
                "Created post title mismatch");
    }

    /**
     * Asserts the stored (created) post has a positive server-assigned ID.
     */
    @And("the created post has a server-assigned id")
    public void theCreatedPostHasAServerAssignedId() {
        Assert.assertTrue(ctx.getLastPost().getId() > 0,
                "Created post should have a server-assigned ID greater than 0");
    }

    /**
     * Calls PUT /posts/{id} with the given data and stores the updated post.
     *
     * @param id     the ID of the post to update
     * @param userId the userId for the updated post
     * @param title  the new title
     * @param body   the new body
     */
    @When("the client updates post {int} with userId {int}, title {string} and body {string}")
    public void theClientUpdatesPost(int id, int userId, String title, String body) {
        ctx.setLastPost(ctx.getPostsClient().updatePost(id, new Post(userId, title, body)));
    }

    /**
     * Asserts the stored (updated) post title matches.
     *
     * @param expectedTitle expected title string
     */
    @Then("the updated post title is {string}")
    public void theUpdatedPostTitleIs(String expectedTitle) {
        Assert.assertEquals(ctx.getLastPost().getTitle(), expectedTitle,
                "Updated post title mismatch");
    }

    /**
     * Calls DELETE /posts/{id} and stores the returned status code.
     *
     * @param id the post ID to delete
     */
    @When("the client deletes post {int}")
    public void theClientDeletesPost(int id) {
        ctx.setLastStatusCode(ctx.getPostsClient().deletePost(id));
    }

    /**
     * Asserts every post in the stored list has a userId greater than zero.
     */
    @Then("every post has a userId greater than 0")
    public void everyPostHasAUserIdGreaterThanZero() {
        List<Post> posts = ctx.getLastPostList();
        Assert.assertNotNull(posts, "Post list should not be null");
        for (Post post : posts) {
            Assert.assertTrue(post.getUserId() > 0,
                    "Post with id " + post.getId() + " should have userId > 0");
        }
    }
}
