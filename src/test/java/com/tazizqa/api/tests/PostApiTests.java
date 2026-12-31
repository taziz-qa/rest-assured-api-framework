package com.tazizqa.api.tests;

import com.tazizqa.api.models.PostPayload;
import com.tazizqa.api.services.PostService;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.tazizqa.api.base.BaseTest;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import org.testng.annotations.DataProvider;

public class PostApiTests extends BaseTest {

    @Test
    public void testGetSinglePost() {
        Response response = PostService.getPost(1);

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("id"), 1);
        Assert.assertNotNull(response.jsonPath().get("userId"));
    }

    @Test
    public void testCreatePost() {
        PostPayload requestBody = new PostPayload("SDET Portfolio", "Testing Rest Assured", 101);

        Response response = PostService.createPost(requestBody);

        Assert.assertEquals(response.statusCode(), 201);

        PostPayload responseBody = response.as(PostPayload.class);
        Assert.assertEquals(responseBody.getTitle(), requestBody.getTitle());
        Assert.assertEquals(responseBody.getBody(), requestBody.getBody());
        Assert.assertNotNull(responseBody.getId());
    }

    @Test
    public void testGetNonExistentPostReturns404() {
        Response response = PostService.getPost(101);

        Assert.assertEquals(response.statusCode(), 404);
    }

    @Test
    public void testGetLastValidPostReturns200() {
        Response response = PostService.getPost(100);

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("id"), 100);
    }

    @Test
    public void testGetPostMatchesSchema() {
        Response response = PostService.getPost(1);

        response.then()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/post-schema.json"));
    }
    @Test
    public void testUpdatePost() {
        PostPayload requestBody = new PostPayload("Updated title", "Updated body", 1);
        requestBody.setId(1);

        Response response = PostService.updatePost(1, requestBody);

        Assert.assertEquals(response.statusCode(), 200);

        PostPayload responseBody = response.as(PostPayload.class);
        Assert.assertEquals(responseBody.getId(), Integer.valueOf(1));
        Assert.assertEquals(responseBody.getTitle(), "Updated title");
        Assert.assertEquals(responseBody.getBody(), "Updated body");
    }

    @Test
    public void testDeletePost() {
        Response response = PostService.deletePost(1);

        Assert.assertEquals(response.statusCode(), 200);
    }
    @DataProvider(name = "validPostIds")
    public Object[][] validPostIds() {
        return new Object[][] { {1}, {25}, {50}, {100} };
    }

    @Test(dataProvider = "validPostIds")
    public void testGetPostByIdReturnsMatchingId(int id) {
        Response response = PostService.getPost(id);

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("id"), id);
    }

    @DataProvider(name = "invalidPostIds")
    public Object[][] invalidPostIds() {
        return new Object[][] { {0}, {101}, {9999} };
    }

    @Test(dataProvider = "invalidPostIds")
    public void testGetInvalidPostIdReturns404(int id) {
        Assert.assertEquals(PostService.getPost(id).statusCode(), 404);
    }
}