@api
Feature: Posts API

  Scenario: GET /posts returns 100 posts
    When the client requests all posts
    Then the response contains 100 posts

  Scenario: GET /posts/1 returns the post with id 1
    When the client requests post with id 1
    Then the post id is 1

  Scenario: GET /posts/1 returns HTTP 200
    When the client requests the status code for post 1
    Then the status code is 200

  Scenario: POST /posts creates a new post
    When the client creates a post with userId 1, title "Test Title" and body "Test Body"
    Then the created post title is "Test Title"
    And the created post has a server-assigned id

  Scenario: PUT /posts/1 updates the post title
    When the client updates post 1 with userId 1, title "Updated Title" and body "Updated Body"
    Then the updated post title is "Updated Title"

  Scenario: DELETE /posts/1 returns HTTP 200
    When the client deletes post 1
    Then the status code is 200

  Scenario: All posts have a valid userId
    When the client requests all posts
    Then every post has a userId greater than 0
