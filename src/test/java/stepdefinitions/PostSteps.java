package stepdefinitions;

import io.cucumber.java.en.*;
import pages.IndexPage;
import pages.LoginPage;

public class PostSteps {

    private final LoginPage loginPage = new LoginPage();
    private final IndexPage indexPage = new IndexPage();

    @Given("user is logged in and on the feed page")
    public void user_is_logged_in_and_on_the_feed_page() {
        loginPage.openPage("https://test.hapifyme.com/login_register.php");
        loginPage.login("alexandraigna90@gmail.com", "Parola123!");
        indexPage.shouldBeVisible();
    }

    @When("user writes a new post {string}")
    public void user_writes_a_new_post(String text) {
        indexPage.createPost(text);
    }

    @When("user clicks on Post button")
    public void user_clicks_on_post_button() {
    }

    @Then("the post {string} should appear in the feed")
    public void the_post_should_appear_in_the_feed(String text) {
        indexPage.shouldSeePost(text);
    }
}
