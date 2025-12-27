package com.praktikum.testing.automation.tests;

import com.praktikum.testing.automation.base.BaseTest;
import com.praktikum.testing.automation.pages.HomePage;
import com.praktikum.testing.automation.pages.ProductDetailPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ViewProductDetailTest extends BaseTest {

    @Test
    public void viewProductDetailSuccessfully() {

        HomePage homePage = new HomePage(driver);
        ProductDetailPage detailPage = new ProductDetailPage(driver);

        homePage.selectFirstProduct();

        Assert.assertTrue(detailPage.isProductTitleDisplayed(),
                "Judul produk tidak tampil");
        Assert.assertTrue(detailPage.isProductPriceDisplayed(),
                "Harga produk tidak tampil");
        Assert.assertTrue(detailPage.isProductDescriptionDisplayed(),
                "Deskripsi produk tidak tampil");
    }
}
