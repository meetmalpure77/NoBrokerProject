package com.StepDefinitionTestNG;

import com.base.DriverManager;
import com.context.TestContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hook {

    public Hook() {}

    @Before
    public void setup() {
        System.out.println("=============== [BEFORE SCENARIO] ===============");
        DriverManager.getDriver().get("https://www.nobroker.in/");
        TestContext.initPages();
        System.out.println("Browser launched and pages initialized");
    }

    @After
    public void teardown() {
        System.out.println("=============== [AFTER SCENARIO] ===============");
        DriverManager.quitDriver();
        System.out.println("Browser closed");
    }
}