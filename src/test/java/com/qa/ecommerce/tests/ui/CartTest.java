package com.qa.ecommerce.tests.ui;

import com.qa.ecommerce.base.BaseTest;
import com.qa.ecommerce.config.ConfigReader;
import com.qa.ecommerce.pages.CartPage;
import com.qa.ecommerce.pages.LoginPage;
import com.qa.ecommerce.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.Arrays;

public class CartTest extends BaseTest {

    private static final String BACKPACK = "Sauce Labs Backpack";
    private static final String BIKE_LIGHT = "Sauce Labs Bike Light";

    private ProductsPage products;

    @BeforeMethod(alwaysRun = true)
    public void login() {
        products = new LoginPage(driver)
                .loginAs(ConfigReader.get("standard.user"), ConfigReader.get("password"));
    }

    @Test(description = "TC_CART_001 - Adding one item updates the cart badge")
    public void addSingleItemUpdatesBadge() {
        products.addToCart(BACKPACK);
        Assert.assertEquals(products.getCartCount(), 1);
    }

    @Test(description = "TC_CART_002 - Adding two items shows both in the cart")
    public void addMultipleItemsShowsAllInCart() {
        products.addToCart(BACKPACK).addToCart(BIKE_LIGHT);
        Assert.assertEquals(products.getCartCount(), 2);

        CartPage cart = products.openCart();
        Assert.assertEquals(cart.getItemNames(), Arrays.asList(BACKPACK, BIKE_LIGHT));
    }

    @Test(description = "TC_CART_003 - Removing an item from the cart")
    public void removeItemFromCart() {
        products.addToCart(BACKPACK).addToCart(BIKE_LIGHT);
        CartPage cart = products.openCart().removeItem(BACKPACK);
        Assert.assertEquals(cart.getItemNames(), Arrays.asList(BIKE_LIGHT));
    }

    @Test(description = "TC_CART_004 - Cart is empty for a fresh session")
    public void cartIsEmptyInitially() {
        Assert.assertEquals(products.getCartCount(), 0);
        Assert.assertTrue(products.openCart().getItemNames().isEmpty());
    }
}
