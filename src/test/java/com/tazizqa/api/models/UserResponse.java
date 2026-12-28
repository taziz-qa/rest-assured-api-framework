package com.tazizqa.api.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record UserResponse(
        int id,
        String name,
        String username,
        String email,
        String phone,
        String website
) {}