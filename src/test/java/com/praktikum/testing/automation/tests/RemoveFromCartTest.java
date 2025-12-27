package com.praktikum.testing.automation.tests;

import com.praktikum.testing.automation.base.BaseTest;
import com.praktikum.testing.automation.pages.CartPage;
import com.praktikum.testing.automation.pages.HomePage;
import com.praktikum.testing.automation.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RemoveFromCartTest extends BaseTest {

    @Test
    public void removeProductFromCart() {

        HomePage homePage = new HomePage(driver);
        ProductPage productPage = new ProductPage(driver);
        CartPage cartPage = new CartPage(driver);

        homePage.selectFirstProduct();
        productPage.addProductToCart();
        productPage.acceptAlert();

        cartPage.openCart();
        cartPage.removeProduct();

        Assert.assertTrue(
                driver.getPageSource().contains("Total"),
                "Produk tidak berhasil dihapus"
        );
    }
}
