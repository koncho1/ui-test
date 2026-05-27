package org.example;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class LoginPage {

    public void openPage() {
        open("https://www.saucedemo.com/");
    }

    public void login(String username, String password) {
        $("#user-name").setValue(username);
        $("#password").setValue(password);
        $("#login-button").click();
    }

    public void assertErrorVisible() {
        $("h3[data-test='error']").shouldBe(visible);
    }
}