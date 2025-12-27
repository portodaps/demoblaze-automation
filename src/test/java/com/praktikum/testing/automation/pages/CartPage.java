package com.praktikum.testing.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;

    By cartMenu = By.id("cartur");
    By productRow = By.xpath("//tr[@class='success']");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartMenu)).click();
    }

    public boolean isProductAdded() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productRow))
                .isDisplayed();
    }

    By deleteButton = By.xpath("//a[text()='Delete']");

    public void removeProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(deleteButton)).click();
    }

}

