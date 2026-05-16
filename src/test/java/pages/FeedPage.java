package pages;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class FeedPage {

    private final SelenideElement feedContainer = $(".feed, .dashboard, .post-list");
    private final ElementsCollection posts = $$(".post, .feed-item, article");
    private final SelenideElement postInput = $("#post-content, textarea, .create-post");
    private final SelenideElement postButton = $("button:contains('Post'), #post-button");

    public void navigateToFeed() {
        $("a[href*='/feed'], .feed-link").shouldBe(visible).click();
    }

    public void shouldSeeFeedContent() {
        feedContainer.shouldBe(visible);
    }

    public void shouldSeeMultiplePosts() {
        posts.shouldHave(sizeGreaterThan(2));
    }

    public void createPost(String content) {
        postInput.shouldBe(visible).setValue(content);
        postButton.shouldBe(visible, enabled).click();
    }

    public void shouldSeePost(String text) {
        posts.findBy(text(text)).shouldBe(visible);
    }
}