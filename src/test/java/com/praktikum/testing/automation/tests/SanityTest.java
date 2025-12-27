package com.praktikum.testing.automation.tests;

import com.praktikum.testing.automation.base.BaseTest;
import org.testng.annotations.Test;

public class SanityTest extends BaseTest {

    @Test
    public void openWebsiteTest() {
        System.out.println("Firefox berhasil membuka website");
    }
}
