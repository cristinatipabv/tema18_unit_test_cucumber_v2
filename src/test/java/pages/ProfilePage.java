package pages;

import com.codeborne.selenide.SelenideElement;
import io.cucumber.datatable.DataTable;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

import java.util.Map;

public class ProfilePage {

    private final SelenideElement profileLink = $("a[href*='/profile'], .profile-link");
    private final SelenideElement usernameDisplay = $(".username, h1.profile-name");
    private final SelenideElement bioField = "#bio, textarea[name='bio']";
    private final SelenideElement locationField = "#location, input[name='location']";
    private final SelenideElement websiteField = "#website, input[name='website']";
    private final SelenideElement saveButton = "button:contains('Save'), button[type='submit']";

    public void navigateToProfile() {
        profileLink.shouldBe(visible).click();
    }

    public void shouldSeeProfileInformation() {
        usernameDisplay.shouldBe(visible);
    }

    public void shouldSeeUsername(String username) {
        usernameDisplay.shouldHave(text(username));
    }

    public void updateProfile(DataTable dataTable) {
        Map<String, String> data = dataTable.asMap(String.class, String.class);

        data.forEach((field, value) -> {
            switch (field.toLowerCase()) {
                case "bio" -> $(bioField).setValue(value);
                case "location" -> $(locationField).setValue(value);
                case "website" -> $(websiteField).setValue(value);
            }
        });

        $(saveButton).shouldBe(visible, enabled).click();
    }

    public void shouldBeUpdatedSuccessfully() {
        $(".success, .alert-success, [role='status']")
                .shouldBe(visible)
                .shouldHave(text("success"), text("updated"));
    }
}