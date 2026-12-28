package com.tazizqa.api.services;

import com.tazizqa.api.utils.SpecBuilder;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserService {

    public static Response getUser(int id) {
        return given()
                .spec(SpecBuilder.getRequestSpec())
                .when()
                .get("/users/" + id);
    }

    public static Response getAllUsers() {
        return given()
                .spec(SpecBuilder.getRequestSpec())
                .when()
                .get("/users");
    }
}