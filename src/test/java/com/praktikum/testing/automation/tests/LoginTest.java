package com.praktikum.testing.automation.tests;

import com.praktikum.testing.automation.base.BaseTest;
import com.praktikum.testing.automation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void loginWithValidCredentials() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.openLoginPopup();
        loginPage.inputUsername("admin");
        loginPage.inputPassword("admin");
        loginPage.clickLoginButton();

        Assert.assertTrue(loginPage.isLoginSuccessful(),
                "Login gagal, welcome text tidak muncul");
    }
}
