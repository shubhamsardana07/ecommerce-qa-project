package com.qa.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By usernameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    /** Logs in and returns the Products page (use for valid credentials). */
    public ProductsPage loginAs(String username, String password) {
        attemptLogin(username, password);
        return new ProductsPage(driver);
    }

    /** Submits the form and stays on the Login page (use for negative tests). */
    public LoginPage attemptLogin(String username, String password) {
        type(usernameField, username);
        type(passwordField, password);
        click(loginButton);
        return this;
    }

    public String getErrorMessage() {
        return text(errorMessage);
    }

    public boolean isErrorDisplayed() {
        return isPresent(errorMessage);
    }
}
