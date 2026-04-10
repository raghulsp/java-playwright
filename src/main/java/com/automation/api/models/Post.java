package com.automation.api.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Represents a post resource from the JSONPlaceholder {@code /posts} endpoint.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Post {

    private int userId;
    private int id;
    private String title;
    private String body;

    /**
     * Default no-arg constructor required by Jackson for deserialisation.
     */
    public Post() {}

    /**
     * Convenience constructor for building a new post payload.
     *
     * @param userId the ID of the user creating the post
     * @param title  the post title
     * @param body   the post body text
     */
    public Post(int userId, String title, String body) {
        this.userId = userId;
        this.title = title;
        this.body = body;
    }

    /**
     * Returns the user ID associated with this post.
     *
     * @return the user ID
     */
    public int getUserId() { return userId; }

    /**
     * Sets the user ID.
     *
     * @param userId the user ID to set
     */
    public void setUserId(int userId) { this.userId = userId; }

    /**
     * Returns the post ID assigned by the server.
     *
     * @return the post ID
     */
    public int getId() { return id; }

    /**
     * Sets the post ID.
     *
     * @param id the post ID to set
     */
    public void setId(int id) { this.id = id; }

    /**
     * Returns the post title.
     *
     * @return the title string
     */
    public String getTitle() { return title; }

    /**
     * Sets the post title.
     *
     * @param title the title to set
     */
    public void setTitle(String title) { this.title = title; }

    /**
     * Returns the post body text.
     *
     * @return the body string
     */
    public String getBody() { return body; }

    /**
     * Sets the post body text.
     *
     * @param body the body to set
     */
    public void setBody(String body) { this.body = body; }

    @Override
    public String toString() {
        return "Post{id=" + id + ", userId=" + userId + ", title='" + title + "'}";
    }
}
