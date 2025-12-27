package com.praktikum.testing.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductDetailPage {

    WebDriver driver;
    WebDriverWait wait;

    // Locators
    By productTitle = By.className("name");
    By productPrice = By.className("price-container");
    By productDescription = By.id("more-information");

    public ProductDetailPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isProductTitleDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle))
                .isDisplayed();
    }

    public boolean isProductPriceDisplayed() {
        return driver.findElement(productPrice).isDisplayed();
    }

    public boolean isProductDescriptionDisplayed() {
        return driver.findElement(productDescription).isDisplayed();
    }
}

