package com.praktikum.testing.automation.tests;

import com.praktikum.testing.automation.base.BaseTest;
import com.praktikum.testing.automation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginNegativeTest extends BaseTest {

    @Test
    public void loginWithInvalidCredentials() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.openLoginPopup();
        loginPage.inputUsername("invalidUser");
        loginPage.inputPassword("wrongPassword");
        loginPage.clickLoginButton();

        // Validasi: welcome text tidak muncul
        Assert.assertFalse(
                driver.getPageSource().contains("Welcome"),
                "Login seharusnya gagal tetapi berhasil"
        );
    }
}
