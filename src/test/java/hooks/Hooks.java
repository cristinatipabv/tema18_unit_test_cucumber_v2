package hooks;

import com.codeborne.selenide.Configuration;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import pages.LoginPage;
import static com.codeborne.selenide.Selenide.closeWebDriver;

public class Hooks {
    private final LoginPage loginPage = new LoginPage();

    @Before
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 10000;
        Configuration.headless = false;
        Configuration.fastSetValue = false;
    }

    @Before("@feed or @profile")
    public void loginBeforeScenario() {
        loginPage.openPage();
        loginPage.login("testuser", "password123");
    }

    @After
    public void tearDown() {
        closeWebDriver();
    }
}

