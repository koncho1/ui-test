package org.example;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class InventoryPage {

    public void assertPageLoaded() {
        $(".title").shouldHave(text("Products"));
    }

    public void addFirstProductToCart() {
        $(".inventory_item button").click();
    }

    public void openCart() {
        $(".shopping_cart_link").click();
    }

    public void sortByPriceLowToHigh() {
        $(".product_sort_container").selectOptionByValue("lohi");
    }

    public void sortByPriceHighToLow() {
        $(".product_sort_container").selectOptionByValue("hilo");
    }

    public double getFirstProductPrice() {
        String priceText = $(".inventory_item_price").getText();
        return Double.parseDouble(priceText.replace("$", ""));
    }
}