package com.automation.api.clients;

import com.automation.api.models.Post;
import com.fasterxml.jackson.core.type.TypeReference;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;

import java.util.List;

/**
 * API client for the {@code /posts} resource on JSONPlaceholder.
 *
 * <p>Covers full CRUD: list, get by ID, create, update, and delete.</p>
 */
public class PostsApiClient extends BaseApiClient {

    private static final String BASE_PATH = "/posts";

    /**
     * Constructs a {@code PostsApiClient} with the given Playwright request context.
     *
     * @param request the API request context
     */
    public PostsApiClient(APIRequestContext request) {
        super(request);
    }

    /**
     * Retrieves all posts.
     *
     * @return a list of all {@link Post} objects
     */
    public List<Post> getAllPosts() {
        APIResponse response = get(BASE_PATH);
        return parseResponse(response, new TypeReference<List<Post>>() {});
    }

    /**
     * Retrieves a single post by its ID.
     *
     * @param id the post ID
     * @return the {@link Post} with the given ID
     */
    public Post getPostById(int id) {
        APIResponse response = get(BASE_PATH + "/" + id);
        return parseResponse(response, Post.class);
    }

    /**
     * Returns the HTTP status code for a GET request on the given post ID.
     *
     * @param id the post ID
     * @return the HTTP status code
     */
    public int getStatusForPost(int id) {
        return get(BASE_PATH + "/" + id).status();
    }

    /**
     * Creates a new post.
     *
     * @param payload the post data to send
     * @return the created {@link Post} with a server-assigned ID
     */
    public Post createPost(Post payload) {
        APIResponse response = post(BASE_PATH, payload);
        return parseResponse(response, Post.class);
    }

    /**
     * Updates an existing post by ID.
     *
     * @param id      the ID of the post to update
     * @param payload the updated post data
     * @return the updated {@link Post}
     */
    public Post updatePost(int id, Post payload) {
        APIResponse response = put(BASE_PATH + "/" + id, payload);
        return parseResponse(response, Post.class);
    }

    /**
     * Deletes a post by ID.
     *
     * @param id the ID of the post to delete
     * @return the HTTP status code of the delete response
     */
    public int deletePost(int id) {
        APIResponse response = delete(BASE_PATH + "/" + id);
        return response.status();
    }
}
