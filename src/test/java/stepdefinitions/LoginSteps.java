package stepdefinitions;

import com.codeborne.selenide.Selenide;
import io.cucumber.java.en.*;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class LoginSteps {

    @Given("user is on the homepage")
    public void userIsOnHomepage() {
        open("/");
    }

    @When("user enters valid username and password")
    public void userEntersValidCredentials() {
        $("#username, [name='username']").setValue("testuser");
        $("#password, [name='password']").setValue("password123");
        $("button[type='submit'], #login-button").click();
    }

    @When("user enters username {string} and password {string}")
    public void userEntersCredentials(String username, String password) {
        $("#username, [name='username']").setValue(username);
        $("#password, [name='password']").setValue(password);
        $("button[type='submit'], #login-button").click();
    }

    @Then("user is redirected to the feed page")
    public void userIsRedirectedToFeed() {
        $("body").shouldHave(text("Feed"), text("Welcome"), text("Post"));
    }

    @Then("user sees error message {string}")
    public void userSeesErrorMessage(String message) {
        $(".error, .alert-danger").shouldBe(visible).shouldHave(text(message));
    }
}