package pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class LoginPage {

    // 🔹 LOCATORI - doar aici!
    private final SelenideElement usernameField = $("#username");
    private final SelenideElement passwordField = $("#password");
    private final SelenideElement loginButton = $("#loginButton");
    private final SelenideElement dashboard = $(".dashboard");

    public void openPage() {
        Selenide.open("https://hapifyme.ro/login");
        $("body").shouldBe(visible);
    }

    public void enterUsername(String username) {
        usernameField.shouldBe(visible, enabled).setValue(username);
    }

    public void enterPassword(String password) {
        passwordField.shouldBe(visible, enabled).setValue(password);
    }

    public void clickLogin() {
        loginButton.shouldBe(visible, enabled).click();
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public void verifyDashboardVisible() {
        $(dashboard).shouldBe(visible);
    }

    public void shouldSeeError(String message) {
        $(".error, .alert-danger, [role='alert'], .invalid-feedback")
                .shouldBe(visible)
                .shouldHave(text(message));
    }
}

