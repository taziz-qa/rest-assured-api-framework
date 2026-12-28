package com.tazizqa.api.services;

import com.tazizqa.api.models.PostPayload;
import com.tazizqa.api.utils.SpecBuilder;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class PostService {

    public static Response getPost(int id) {
        return given()
                .spec(SpecBuilder.getRequestSpec())
                .when()
                .get("/posts/" + id);
    }

    public static Response createPost(PostPayload payload) {
        return given()
                .spec(SpecBuilder.getRequestSpec())
                .body(payload)
                .when()
                .post("/posts");
    }
    public static Response updatePost(int id, PostPayload payload) {
        return given()
                .spec(SpecBuilder.getRequestSpec())
                .body(payload)
                .when()
                .put("/posts/" + id);
    }

    public static Response deletePost(int id) {
        return given()
                .spec(SpecBuilder.getRequestSpec())
                .when()
                .delete("/posts/" + id);
    }
}