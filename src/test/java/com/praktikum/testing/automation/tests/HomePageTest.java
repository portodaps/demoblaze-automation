package com.praktikum.testing.automation.tests;

import com.praktikum.testing.automation.base.BaseTest;
import com.praktikum.testing.automation.pages.HomePage;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    @Test
    public void openFirstProductTest() {
        HomePage homePage = new HomePage(driver);
        homePage.selectFirstProduct();
    }
}
