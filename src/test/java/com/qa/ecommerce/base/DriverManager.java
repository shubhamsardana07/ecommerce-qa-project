package com.qa.ecommerce.base;

import org.openqa.selenium.WebDriver;

/** Holds one WebDriver per thread so listeners can reach it (e.g. for screenshots). */
public final class DriverManager {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverManager() {}

    public static WebDriver get() {
        return DRIVER.get();
    }

    public static void set(WebDriver driver) {
        DRIVER.set(driver);
    }

    public static void unload() {
        DRIVER.remove();
    }
}
