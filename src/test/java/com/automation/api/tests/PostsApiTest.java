package com.automation.api.tests;

import com.automation.api.clients.PostsApiClient;
import com.automation.api.models.Post;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

/**
 * API tests for the {@code /posts} resource on JSONPlaceholder.
 */
public class PostsApiTest extends BaseApiTest {

    private PostsApiClient postsClient;

    /**
     * Initialises the {@link PostsApiClient} after the base context is set up.
     */
    @BeforeMethod(alwaysRun = true)
    @Override
    public void setUpApiContext() {
        super.setUpApiContext();
        postsClient = new PostsApiClient(requestContext);
    }

    @Test(groups = "api", description = "GET /posts should return 100 posts")
    public void testGetAllPostsReturns100() {
        List<Post> posts = postsClient.getAllPosts();
        Assert.assertNotNull(posts, "Posts list should not be null");
        Assert.assertEquals(posts.size(), 100, "JSONPlaceholder should return exactly 100 posts");
    }

    @Test(groups = "api", description = "GET /posts/1 should return post with id=1")
    public void testGetPostById() {
        Post post = postsClient.getPostById(1);
        Assert.assertNotNull(post, "Post should not be null");
        Assert.assertEquals(post.getId(), 1, "Post ID should be 1");
        Assert.assertNotNull(post.getTitle(), "Post title should not be null");
        Assert.assertFalse(post.getTitle().isEmpty(), "Post title should not be empty");
    }

    @Test(groups = "api", description = "GET /posts/1 should return HTTP 200")
    public void testGetPostStatusCode() {
        int status = postsClient.getStatusForPost(1);
        Assert.assertEquals(status, 200, "GET /posts/1 should return HTTP 200");
    }

    @Test(groups = "api", description = "POST /posts should create a new post and return HTTP 201")
    public void testCreatePost() {
        Post payload = new Post(1, "Test Title", "Test body content");
        Post created = postsClient.createPost(payload);
        Assert.assertNotNull(created, "Created post should not be null");
        Assert.assertEquals(created.getTitle(), "Test Title",
                "Created post title should match the payload");
        Assert.assertEquals(created.getBody(), "Test body content",
                "Created post body should match the payload");
        Assert.assertTrue(created.getId() > 0, "Created post should have a server-assigned ID");
    }

    @Test(groups = "api", description = "PUT /posts/1 should update the post title")
    public void testUpdatePost() {
        Post payload = new Post(1, "Updated Title", "Updated body");
        Post result = postsClient.updatePost(1, payload);
        Assert.assertNotNull(result, "Updated post should not be null");
        Assert.assertEquals(result.getTitle(), "Updated Title",
                "Updated post title should match");
    }

    @Test(groups = "api", description = "DELETE /posts/1 should return HTTP 200")
    public void testDeletePost() {
        int status = postsClient.deletePost(1);
        Assert.assertEquals(status, 200, "DELETE /posts/1 should return HTTP 200");
    }

    @Test(groups = "api", description = "All posts should have a valid userId (greater than 0)")
    public void testAllPostsHaveValidUserId() {
        List<Post> posts = postsClient.getAllPosts();
        for (Post post : posts) {
            Assert.assertTrue(post.getUserId() > 0,
                    "Post " + post.getId() + " should have a valid userId");
        }
    }
}
