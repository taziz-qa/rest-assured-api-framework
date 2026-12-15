package com.tazizqa.api.base;

import com.tazizqa.api.config.ConfigManager;
import org.testng.annotations.BeforeSuite;

public class BaseTest {

    @BeforeSuite
    public void setUp() {
        System.out.println("Running API tests against: " + ConfigManager.get("base.uri"));
    }
}