package com.praktikum.testing.automation.tests;

import com.praktikum.testing.automation.base.BaseTest;
import com.praktikum.testing.automation.pages.SignUpPage;
import org.testng.annotations.Test;

public class SignUpTest extends BaseTest {

    @Test
    public void signUpWithValidData() throws InterruptedException {
        SignUpPage signUpPage = new SignUpPage(driver);

        signUpPage.openSignUpModal();
        Thread.sleep(1000);

        String username = "user" + System.currentTimeMillis();
        String password = "password123";

        signUpPage.signUp(username, password);

        Thread.sleep(2000);
        driver.switchTo().alert().accept();
    }
}
