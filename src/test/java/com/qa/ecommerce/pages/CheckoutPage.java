package com.qa.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {

    private final By firstName = By.id("first-name");
    private final By lastName = By.id("last-name");
    private final By postalCode = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By errorMessage = By.cssSelector("[data-test='error']");
    private final By itemTotal = By.cssSelector(".summary_subtotal_label");
    private final By tax = By.cssSelector(".summary_tax_label");
    private final By total = By.cssSelector(".summary_total_label");
    private final By finishButton = By.id("finish");
    private final By confirmationHeader = By.cssSelector(".complete-header");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public CheckoutPage enterDetails(String first, String last, String zip) {
        type(firstName, first);
        type(lastName, last);
        type(postalCode, zip);
        return this;
    }

    public CheckoutPage continueToOverview() {
        click(continueButton);
        return this;
    }

    public String getErrorMessage() {
        return text(errorMessage);
    }

    public double getItemTotal() {
        return parseMoney(text(itemTotal));
    }

    public double getTax() {
        return parseMoney(text(tax));
    }

    public double getTotal() {
        return parseMoney(text(total));
    }

    public CheckoutPage finish() {
        click(finishButton);
        return this;
    }

    public String getConfirmationMessage() {
        return text(confirmationHeader);
    }

    private double parseMoney(String label) {
        return Double.parseDouble(label.replaceAll("[^0-9.]", ""));
    }
}
