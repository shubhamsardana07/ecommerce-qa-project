package com.qa.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;
import java.util.stream.Collectors;

public class ProductsPage extends BasePage {

    private final By pageTitle = By.cssSelector(".title");
    private final By productNames = By.cssSelector(".inventory_item_name");
    private final By productPrices = By.cssSelector(".inventory_item_price");
    private final By sortDropdown = By.cssSelector(".product_sort_container");
    private final By cartBadge = By.cssSelector(".shopping_cart_badge");
    private final By cartLink = By.cssSelector(".shopping_cart_link");
    private final By menuButton = By.id("react-burger-menu-btn");
    private final By logoutLink = By.id("logout_sidebar_link");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return isPresent(pageTitle) && text(pageTitle).equals("Products");
    }

    public List<String> getProductNames() {
        visible(productNames);
        return driver.findElements(productNames).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public List<Double> getProductPrices() {
        visible(productPrices);
        return driver.findElements(productPrices).stream()
                .map(e -> Double.parseDouble(e.getText().replace("$", "")))
                .collect(Collectors.toList());
    }

    /** @param visibleText e.g. "Name (A to Z)", "Name (Z to A)", "Price (low to high)", "Price (high to low)" */
    public ProductsPage sortBy(String visibleText) {
        new Select(visible(sortDropdown)).selectByVisibleText(visibleText);
        return this;
    }

    public ProductsPage addToCart(String productName) {
        click(By.xpath("//div[contains(@class,'inventory_item_name') and normalize-space(text())='" + productName + "']"
                + "/ancestor::div[@class='inventory_item']//button"));
        return this;
    }

    public int getCartCount() {
        return isPresent(cartBadge) ? Integer.parseInt(text(cartBadge)) : 0;
    }

    public CartPage openCart() {
        click(cartLink);
        return new CartPage(driver);
    }

    public LoginPage logout() {
        click(menuButton);
        click(logoutLink);
        return new LoginPage(driver);
    }
}
