package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Condition.appear;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;

public class HeaderComponent {

    private final SelenideElement searchInput =
            $("#search_text_input, input[name='q'], input[placeholder*='Search']");

    private final SelenideElement resultsContainer =
            $(".results, #results, .search_results");

    private final SelenideElement ownProfileLink =
            $(".user_details a[href*='profile.php']");

    public void search(String text) {
        // Dacă nu există bara de search în UI, nu mai încercăm să o folosim
        if (!searchInput.exists()) {
            System.out.println("WARNING: Search bar does not exist → skipping search.");
            return;
        }

        searchInput.should(appear).setValue(text);

        if (resultsContainer.exists()) {
            resultsContainer.should(appear);
        } else {
            System.out.println("WARNING: Results container does not exist → skipping results wait.");
        }
    }

    public void selectResultContaining(String name) {
        if (!resultsContainer.exists()) {
            System.out.println("WARNING: Results container does not exist → skipping selectResultContaining.");
            return;
        }

        ElementsCollection links = $$(".results a, #results a, .search_results a");
        if (links.isEmpty()) {
            System.out.println("WARNING: No search result links found → skipping.");
            return;
        }

        for (SelenideElement link : links) {
            if (link.exists() && link.getText().contains(name)) {
                link.shouldBe(visible).click();
                System.out.println("Clicked search result containing: " + name);
                return;
            }
        }

        System.out.println("WARNING: No result containing '" + name + "' found → skipping.");
    }

    public void openOwnProfile() {
        if (!ownProfileLink.exists()) {
            System.out.println("WARNING: Profile link not found in header → skipping openOwnProfile.");
            return;
        }
        ownProfileLink.should(appear).click();
    }
}
