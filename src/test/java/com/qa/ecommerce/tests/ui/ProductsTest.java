package com.qa.ecommerce.tests.ui;

import com.qa.ecommerce.base.BaseTest;
import com.qa.ecommerce.config.ConfigReader;
import com.qa.ecommerce.pages.LoginPage;
import com.qa.ecommerce.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProductsTest extends BaseTest {

    private ProductsPage products;

    @BeforeMethod(alwaysRun = true)
    public void login() {
        products = new LoginPage(driver)
                .loginAs(ConfigReader.get("standard.user"), ConfigReader.get("password"));
    }

    @Test(description = "TC_PROD_001 - Six products are listed")
    public void sixProductsAreDisplayed() {
        Assert.assertEquals(products.getProductNames().size(), 6);
    }

    @Test(description = "TC_PROD_002 - Sort by name A to Z")
    public void sortByNameAscending() {
        List<String> actual = products.sortBy("Name (A to Z)").getProductNames();
        List<String> expected = new ArrayList<>(actual);
        Collections.sort(expected);
        Assert.assertEquals(actual, expected);
    }

    @Test(description = "TC_PROD_003 - Sort by name Z to A")
    public void sortByNameDescending() {
        List<String> actual = products.sortBy("Name (Z to A)").getProductNames();
        List<String> expected = new ArrayList<>(actual);
        expected.sort(Collections.reverseOrder());
        Assert.assertEquals(actual, expected);
    }

    @Test(description = "TC_PROD_004 - Sort by price low to high")
    public void sortByPriceAscending() {
        List<Double> actual = products.sortBy("Price (low to high)").getProductPrices();
        List<Double> expected = new ArrayList<>(actual);
        Collections.sort(expected);
        Assert.assertEquals(actual, expected);
    }

    @Test(description = "TC_PROD_005 - Sort by price high to low")
    public void sortByPriceDescending() {
        List<Double> actual = products.sortBy("Price (high to low)").getProductPrices();
        List<Double> expected = new ArrayList<>(actual);
        expected.sort(Collections.reverseOrder());
        Assert.assertEquals(actual, expected);
    }
}
