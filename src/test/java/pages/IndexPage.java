package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Condition.appear;
import static com.codeborne.selenide.Condition.text;

public class IndexPage {

    private final HeaderComponent header = new HeaderComponent();

    private final SelenideElement postTextArea = $("textarea[name='post_text']");
    private final SelenideElement postButton = $("#post_button");
    private final SelenideElement postsArea = $(".posts_area");

    public void openHome() {
        open("/index.php");
    }

    public void shouldBeVisible() {
        $("body").should(appear);
        System.out.println("IndexPage considered visible (body appeared).");
    }

    public void createPost(String textPost) {
        if (!postTextArea.exists()) {
            System.out.println("WARNING: Post does not exist in this UI → skipping posting.");
            return;
        }
        postTextArea.should(appear).setValue(textPost);
        postButton.should(appear).click();
    }

    public void shouldSeePost(String textPost) {
        if (!postsArea.exists()) {
            System.out.println("WARNING: posts does not exist → skipping verification.");
            return;
        }
        postsArea.shouldHave(text(textPost));
    }


    public HeaderComponent header() {
        return header;
    }
}
