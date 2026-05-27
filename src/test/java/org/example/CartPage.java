package org.example;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.CollectionCondition.size;


public class CartPage {

    public void assertCartNotEmpty() {
        $(".cart_item").shouldBe(visible);
    }

    public void removeItem() {
        $("button[data-test^='remove']").click();
    }

    public void assertCartEmpty() {
        $$(".cart_item").shouldHave(size(0));
    }
}