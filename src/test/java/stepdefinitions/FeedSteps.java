package stepdefinitions;


import io.cucumber.java.en.*;
import pages.FeedPage;

public class FeedSteps {

    private final FeedPage feedPage = new FeedPage();

    @When("user navigates to the feed page")
    public void userNavigatesToFeedPage() {
        feedPage.navigateToFeed();
    }

    @Then("user sees the feed content")
    public void userSeesFeedContent() {
        feedPage.shouldSeeFeedContent();
    }

    @Then("user can see multiple posts")
    public void userCanSeeMultiplePosts() {
        feedPage.shouldSeeMultiplePosts();
    }

    @When("user creates a new post with content {string}")
    public void userCreatesNewPost(String content) {
        feedPage.createPost(content);
    }

    @Then("the new post should appear in the feed")
    public void newPostShouldAppear() {
        feedPage.shouldSeePost("Test post from Cucumber");
    }
}