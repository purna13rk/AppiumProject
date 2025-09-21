package com.mt.tests;

import com.mt.automation.BaseTest;
import com.mt.pages.LoginPage;
import com.mt.pages.ProductsPage;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class AddProductToCart extends BaseTest {


    @Test
    public void verifyProductAddingToCart(){
        LoginPage loginPage = new LoginPage(driver);
        ProductsPage productsPage = new ProductsPage(driver);
        loginPage.login("standard_user","secret_sauce");
        productsPage.scrollToElementAndClick();
    }
}
