package com.qa.ecommerce.utils;

import com.qa.ecommerce.base.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

/** Logs results and saves a screenshot whenever a UI test fails. */
public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("[START] " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("[PASS ] " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("[FAIL ] " + result.getName() + " -> " + result.getThrowable());
        WebDriver driver = DriverManager.get();
        if (driver != null) { // API and DB tests have no browser
            var path = ScreenshotUtil.capture(driver, result.getName());
            if (path != null) {
                System.out.println("        Screenshot: " + path);
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("[SKIP ] " + result.getName());
    }
}
