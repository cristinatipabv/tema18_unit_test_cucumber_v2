package stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import pages.ProfilePage;

public class ProfileSteps {

    private final ProfilePage profilePage = new ProfilePage();

    @When("user navigates to profile page")
    public void userNavigatesToProfilePage() {
        profilePage.navigateToProfile();
    }

    @Then("user sees their profile information")
    public void userSeesProfileInformation() {
        profilePage.shouldSeeProfileInformation();
    }

    @Then("user sees username {string}")
    public void userSeesUsername(String username) {
        profilePage.shouldSeeUsername(username);
    }


    @When("user updates profile with the following data:")
    public void userUpdatesProfile(DataTable dataTable) {
        profilePage.updateProfile(dataTable);
    }

    @Then("profile should be updated successfully")
    public void profileShouldBeUpdatedSuccessfully() {
        profilePage.shouldBeUpdatedSuccessfully();
    }
}