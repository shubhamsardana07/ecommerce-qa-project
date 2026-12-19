package com.qa.ecommerce.tests.ui;

import com.qa.ecommerce.base.BaseTest;
import com.qa.ecommerce.config.ConfigReader;
import com.qa.ecommerce.pages.LoginPage;
import com.qa.ecommerce.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(description = "TC_LOGIN_001 - Valid user can log in")
    public void validLoginShowsProductsPage() {
        ProductsPage products = new LoginPage(driver)
                .loginAs(ConfigReader.get("standard.user"), ConfigReader.get("password"));
        Assert.assertTrue(products.isLoaded(), "Products page should be displayed after login");
    }

    @Test(description = "TC_LOGIN_002 - Locked out user is blocked")
    public void lockedOutUserSeesError() {
        LoginPage login = new LoginPage(driver)
                .attemptLogin(ConfigReader.get("locked.user"), ConfigReader.get("password"));
        Assert.assertEquals(login.getErrorMessage(),
                "Epic sadface: Sorry, this user has been locked out.");
    }

    @DataProvider(name = "invalidCredentials")
    public Object[][] invalidCredentials() {
        return new Object[][]{
                // username, password, expected error
                {"standard_user", "wrong_password", "Epic sadface: Username and password do not match any user in this service"},
                {"unknown_user", "secret_sauce", "Epic sadface: Username and password do not match any user in this service"},
                {"", "secret_sauce", "Epic sadface: Username is required"},
                {"standard_user", "", "Epic sadface: Password is required"},
        };
    }

    @Test(dataProvider = "invalidCredentials", description = "TC_LOGIN_003-006 - Invalid / missing credentials")
    public void invalidCredentialsShowError(String username, String password, String expectedError) {
        LoginPage login = new LoginPage(driver).attemptLogin(username, password);
        Assert.assertTrue(login.isErrorDisplayed(), "An error message should be displayed");
        Assert.assertEquals(login.getErrorMessage(), expectedError);
    }

    @Test(description = "TC_LOGIN_007 - Logout returns user to login page")
    public void logoutReturnsToLoginPage() {
        ProductsPage products = new LoginPage(driver)
                .loginAs(ConfigReader.get("standard.user"), ConfigReader.get("password"));
        products.logout();
        Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo.com"));
        Assert.assertTrue(driver.findElement(org.openqa.selenium.By.id("login-button")).isDisplayed());
    }
}
