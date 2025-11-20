package com.context;

import com.base.DriverManager;
import com.pages.HomePages;

public class TestContext {

    public static HomePages home;

    public static void initPages() {
        DriverManager.getDriver();
        home = new HomePages();
    }
}