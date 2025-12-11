package stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import pages.IndexPage;
import pages.LoginPage;
import pages.ProfilePage;

import java.util.List;
import java.util.Map;

public class ProfileSteps {

    private final LoginPage loginPage     = new LoginPage();
    private final IndexPage indexPage     = new IndexPage();
    private final ProfilePage profilePage = new ProfilePage();

    @Given("user is logged in and on the feed page for profile actions")
    public void user_is_logged_in_and_on_the_feed_page_for_profile_actions() {
        loginPage.openPage("https://test.hapifyme.com/login_register.php");
        loginPage.login("alexandraigna90@gmail.com", "Parola123!");
        indexPage.shouldBeVisible();
    }

    @When("user searches for {string} in the top search bar")
    public void user_searches_for_in_the_top_search_bar(String name) {
        indexPage.header().search(name);
    }

    @When("user selects the result containing {string}")
    public void user_selects_the_result_containing(String name) {
        indexPage.header().selectResultContaining(name);
    }

    @Then("user should see profile page for user containing {string}")
    public void user_should_see_profile_page_for_user_containing(String name) {
        profilePage.shouldContainTextAnywhere(name);
    }

    @When("user opens own profile page")
    public void user_opens_own_profile_page() {
        // nu mai folosim header, mergem direct pe pagina de settings/profil
        profilePage.openSettingsPage();
    }

    @When("user updates profile settings:")
    public void user_updates_profile_settings(DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> row : rows) {
            String setting = row.get("setting");
            String value   = row.get("value");
            profilePage.updateSetting(setting, value);
        }
        profilePage.saveChanges();
    }

    @Then("profile info should contain {string}")
    public void profile_info_should_contain(String value) {
        switch (value) {
            case "Automation"      -> profilePage.shouldHaveFirstName(value);
            case "Student"         -> profilePage.shouldHaveLastName(value);
            case "Just About Me"   -> profilePage.shouldHaveAboutMe(value);
            default                -> profilePage.shouldContainTextAnywhere(value);
        }
    }
}
