package com.qa.ecommerce.tests.ui;

import com.qa.ecommerce.base.BaseTest;
import com.qa.ecommerce.config.ConfigReader;
import com.qa.ecommerce.pages.CheckoutPage;
import com.qa.ecommerce.pages.LoginPage;
import com.qa.ecommerce.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    private ProductsPage products;

    @BeforeMethod(alwaysRun = true)
    public void login() {
        products = new LoginPage(driver)
                .loginAs(ConfigReader.get("standard.user"), ConfigReader.get("password"));
    }

    @Test(description = "TC_CHK_001 - End-to-end purchase (login > add > checkout > confirmation)")
    public void completePurchaseEndToEnd() {
        CheckoutPage checkout = products
                .addToCart("Sauce Labs Backpack")
                .openCart()
                .checkout()
                .enterDetails("Test", "User", "142001")
                .continueToOverview()
                .finish();

        Assert.assertEquals(checkout.getConfirmationMessage(), "Thank you for your order!");
    }

    @Test(description = "TC_CHK_002 - Order total = item total + tax")
    public void orderTotalIsItemTotalPlusTax() {
        CheckoutPage overview = products
                .addToCart("Sauce Labs Backpack")
                .addToCart("Sauce Labs Bike Light")
                .openCart()
                .checkout()
                .enterDetails("Test", "User", "142001")
                .continueToOverview();

        Assert.assertEquals(overview.getItemTotal(), 39.98, 0.001, "Item total");
        Assert.assertEquals(overview.getTotal(), overview.getItemTotal() + overview.getTax(), 0.01,
                "Total should equal item total + tax");
    }

    @Test(description = "TC_CHK_003 - First name is mandatory")
    public void firstNameIsRequired() {
        CheckoutPage checkout = products.addToCart("Sauce Labs Backpack").openCart().checkout()
                .enterDetails("", "User", "142001").continueToOverview();
        Assert.assertEquals(checkout.getErrorMessage(), "Error: First Name is required");
    }

    @Test(description = "TC_CHK_004 - Last name is mandatory")
    public void lastNameIsRequired() {
        CheckoutPage checkout = products.addToCart("Sauce Labs Backpack").openCart().checkout()
                .enterDetails("Test", "", "142001").continueToOverview();
        Assert.assertEquals(checkout.getErrorMessage(), "Error: Last Name is required");
    }

    @Test(description = "TC_CHK_005 - Postal code is mandatory")
    public void postalCodeIsRequired() {
        CheckoutPage checkout = products.addToCart("Sauce Labs Backpack").openCart().checkout()
                .enterDetails("Test", "User", "").continueToOverview();
        Assert.assertEquals(checkout.getErrorMessage(), "Error: Postal Code is required");
    }
}
