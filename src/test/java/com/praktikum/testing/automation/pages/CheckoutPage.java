package com.praktikum.testing.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {

    WebDriver driver;
    WebDriverWait wait;

    // Locators
    By placeOrderButton = By.xpath("//button[text()='Place Order']");
    By nameField = By.id("name");
    By countryField = By.id("country");
    By cityField = By.id("city");
    By cardField = By.id("card");
    By monthField = By.id("month");
    By yearField = By.id("year");
    By purchaseButton = By.xpath("//button[text()='Purchase']");
    By successPopup = By.xpath("//h2[text()='Thank you for your purchase!']");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickPlaceOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(placeOrderButton)).click();
    }

    public void fillCheckoutForm() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameField))
                .sendKeys("David");
        driver.findElement(countryField).sendKeys("Indonesia");
        driver.findElement(cityField).sendKeys("Jakarta");
        driver.findElement(cardField).sendKeys("4111111111111111");
        driver.findElement(monthField).sendKeys("12");
        driver.findElement(yearField).sendKeys("2025");
    }

    public void clickPurchase() {
        driver.findElement(purchaseButton).click();
    }

    public boolean isPurchaseSuccessful() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successPopup))
                .isDisplayed();
    }
}
