package com.tazizqa.api.tests;

import com.tazizqa.api.base.BaseTest;
import com.tazizqa.api.models.UserResponse;
import com.tazizqa.api.services.UserService;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class UserApiTests extends BaseTest {

    @Test
    public void testGetSingleUser() {
        Response response = UserService.getUser(1);

        Assert.assertEquals(response.statusCode(), 200);

        UserResponse user = response.as(UserResponse.class);
        Assert.assertEquals(user.id(), 1);
        Assert.assertNotNull(user.name());
        Assert.assertTrue(user.email().contains("@"));
    }

    @Test
    public void testGetAllUsersReturnsTen() {
        Response response = UserService.getAllUsers();

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().getList("id").size(), 10);
    }

    @Test
    public void testGetNonExistentUserReturns404() {
        Response response = UserService.getUser(11);

        Assert.assertEquals(response.statusCode(), 404);
    }

    @Test
    public void testGetUserMatchesSchema() {
        UserService.getUser(1)
                .then()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/user-schema.json"));
    }
}