package com.tazizqa.api.utils;
import com.tazizqa.api.config.ConfigManager;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class SpecBuilder {

    public static RequestSpecification getRequestSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(ConfigManager.get("base.uri"))
                .setContentType(ContentType.JSON)
                .log(LogDetail.ALL)
                .build();
    }
}
