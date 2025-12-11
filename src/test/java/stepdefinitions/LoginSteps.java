package stepdefinitions;

import io.cucumber.java.en.*;
import pages.IndexPage;
import pages.LoginPage;

import static com.codeborne.selenide.WebDriverRunner.url;
import static org.assertj.core.api.Assertions.assertThat;

public class LoginSteps {

    private final LoginPage loginPage = new LoginPage();
    private final IndexPage indexPage = new IndexPage();

    private String tempEmail;
    private String tempPassword;

    @Given("user opens login page {string}")
    public void user_opens_login_page(String loginUrl) {
        loginPage.openPage(loginUrl);
    }

    @When("user enters email {string}")
    public void user_enters_email(String email) {
        tempEmail = email;
    }

    @When("user enters password {string}")
    public void user_enters_password(String password) {
        tempPassword = password;
    }

    @When("user clicks on login button")
    public void user_clicks_on_login_button() {
        loginPage.login(tempEmail, tempPassword);
    }

    @Then("user should be redirected to {string}")
    public void user_should_be_redirected_to(String expectedPath) {
        assertThat(url()).contains(expectedPath);
    }

    @Then("user should see the feed")
    public void user_should_see_the_feed() {
        indexPage.shouldBeVisible();
    }

    @Then("user should see login error message {string}")
    public void user_should_see_login_error_message(String expectedError) {
        loginPage.shouldSeeLoginError(expectedError);
    }
}
