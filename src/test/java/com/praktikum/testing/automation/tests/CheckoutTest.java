package com.praktikum.testing.automation.tests;

import com.praktikum.testing.automation.base.BaseTest;
import com.praktikum.testing.automation.pages.CartPage;
import com.praktikum.testing.automation.pages.CheckoutPage;
import com.praktikum.testing.automation.pages.HomePage;
import com.praktikum.testing.automation.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    @Test
    public void checkoutProductSuccessfully() {

        HomePage homePage = new HomePage(driver);
        ProductPage productPage = new ProductPage(driver);
        CartPage cartPage = new CartPage(driver);
        CheckoutPage checkoutPage = new CheckoutPage(driver);

        homePage.selectFirstProduct();
        productPage.addProductToCart();
        productPage.acceptAlert();

        cartPage.openCart();
        checkoutPage.clickPlaceOrder();
        checkoutPage.fillCheckoutForm();
        checkoutPage.clickPurchase();

        Assert.assertTrue(checkoutPage.isPurchaseSuccessful(),
                "Checkout gagal, pesan sukses tidak muncul");
    }
}
