package stepdefinitions;

import io.cucumber.java.en.*;
import pages.LoginPage;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;


public class LoginSteps {

    private final LoginPage loginPage = new LoginPage();

    @Given("user is on the homepage")
    public void userIsOnHomepage() {
        loginPage.openPage();
    }

    @When("user enters valid username and password")
    public void userEntersValidCredentials() {
        loginPage.login("testuser", "password123");
    }

    @When("user enters username {string} and password {string}")
    public void userEntersCredentials(String username, String password) {
        if (!username.isEmpty()) {
            loginPage.enterUsername(username);
        }
        if (!password.isEmpty()) {
            loginPage.enterPassword(password);
        }
    }

    @When("user clicks login button")
    public void userClicksLoginButton() {
        loginPage.clickLogin();
    }

    @Then("user is redirected to the feed page")
    public void userIsRedirectedToFeed() {
        loginPage.verifyDashboardVisible();    }

    @Then("user sees error message {string}")
    public void userSeesErrorMessage(String message) {
        loginPage.shouldSeeError(message);    }
}