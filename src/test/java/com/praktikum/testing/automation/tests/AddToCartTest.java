package com.praktikum.testing.automation.tests;

import com.praktikum.testing.automation.base.BaseTest;
import com.praktikum.testing.automation.pages.CartPage;
import com.praktikum.testing.automation.pages.HomePage;
import com.praktikum.testing.automation.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AddToCartTest extends BaseTest {

    @Test
    public void addProductToCartSuccessfully() {

        HomePage homePage = new HomePage(driver);
        ProductPage productPage = new ProductPage(driver);
        CartPage cartPage = new CartPage(driver);

        homePage.selectFirstProduct();
        productPage.addProductToCart();
        productPage.acceptAlert();

        cartPage.openCart();
        Assert.assertTrue(cartPage.isProductAdded(),
                "Produk tidak muncul di cart");
    }
}
