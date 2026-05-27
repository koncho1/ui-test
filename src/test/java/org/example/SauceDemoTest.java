package org.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.WebDriverRunner;
import org.openqa.selenium.firefox.FirefoxOptions;

import static org.junit.jupiter.api.Assertions.assertTrue;


public class SauceDemoTest {

    LoginPage loginPage = new LoginPage();
    InventoryPage inventoryPage = new InventoryPage();
    CartPage cartPage = new CartPage();



    @BeforeAll
    static void setup() {
        Configuration.browser = "firefox";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 10000;
        Configuration.headless = false;

        FirefoxOptions options = new FirefoxOptions();
        Configuration.browserCapabilities = options;
    }
    @AfterEach
    void tearDown() {
        WebDriverRunner.closeWebDriver();
    }

    //1. Open page
    //2. Login as standard user
    //3. Check if inventory page loaded correctly
    @Test
    void shouldLoginWithValidCredentials() {
        loginPage.openPage();
        loginPage.login("standard_user", "secret_sauce");

        inventoryPage.assertPageLoaded();
    }

    //1. Open page
    //2. Login using invalid credentials
    //3. Check if error is visible
    @Test
    void shouldShowErrorForInvalidLogin() {
        loginPage.openPage();
        loginPage.login("wrong_user", "wrong_password");

        loginPage.assertErrorVisible();
    }

    //1. Open page
    //2. Login as standard user
    //3. Add the first visible product to cart
    //4. Open the Cart Page
    //5. Check if the cart contains any items
    @Test
    void shouldAddProductToCart() {
        loginPage.openPage();
        loginPage.login("standard_user", "secret_sauce");

        inventoryPage.addFirstProductToCart();
        inventoryPage.openCart();

        cartPage.assertCartNotEmpty();
    }

    //1. Open page
    //2. Login as standard user
    //3. Add the first visible product to cart
    //4. Open the Cart Page
    //5. Remove the item from the cart
    //6. Check if the cart is empty
    @Test
    void shouldRemoveProductFromCart() {
        loginPage.openPage();
        loginPage.login("standard_user", "secret_sauce");

        inventoryPage.addFirstProductToCart();
        inventoryPage.openCart();

        cartPage.removeItem();
        cartPage.assertCartEmpty();
    }

    //1. Open page
    //2. Login as standard user
    //3. Set sorting to low-high by price
    //4. Check the price of the first product
    //5. Set sorting to high-low by price
    //6. Check the price of the first product
    //7. Check if the price of the first product now is higher than it was in
    //   the low-high sorting case
    @Test
    void shouldSortProductsByPrice() {
        loginPage.openPage();
        loginPage.login("standard_user", "secret_sauce");

        inventoryPage.assertPageLoaded();

        inventoryPage.sortByPriceLowToHigh();
        double lowestPrice = inventoryPage.getFirstProductPrice();

        inventoryPage.sortByPriceHighToLow();
        double highestPrice = inventoryPage.getFirstProductPrice();

        assertTrue(highestPrice > lowestPrice);
    }
}