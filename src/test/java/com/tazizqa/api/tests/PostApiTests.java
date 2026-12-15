package com.tazizqa.api.tests;

import com.tazizqa.api.models.PostPayload;
import com.tazizqa.api.services.PostService;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.tazizqa.api.base.BaseTest;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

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
}