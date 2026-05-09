package pages;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class LoginPage {

    // 🔹 LOCATORI - doar aici!
    private final String usernameField = "#username";
    private final String passwordField = "#password";
    private final String loginButton = "#loginButton";
    private final String dashboard = ".dashboard";

    public void openPage() {
        open("https://hapifyme.ro/login");
    }

    public void enterUsername(String username) {
        $(usernameField).setValue(username);
    }

    public void enterPassword(String password) {
        $(passwordField).setValue(password);
    }

    public void clickLogin() {
        $(loginButton).click();
    }

    public void verifyDashboardVisible() {
        $(dashboard).shouldBe(visible);
    }
}
