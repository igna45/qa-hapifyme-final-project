package pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.TimeoutException;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Condition.appear;
import static com.codeborne.selenide.Condition.editable;
import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;

public class LoginPage {

    private final SelenideElement emailInput =
            $("#login_email, #email, input[name='log_email']");
    private final SelenideElement passwordInput =
            $("#login_password, #password, input[name='log_password']");
    private final SelenideElement loginButton =
            $("input[type='submit'], button[type='submit'], input[name='login_button']");

    public void openPage(String url) {
        open(url);
        emailInput.should(appear).shouldBe(editable);
    }

    public void setEmail(String email) {
        emailInput.shouldBe(visible, enabled).setValue(email);
    }

    public void setPassword(String password) {
        passwordInput.shouldBe(visible, enabled).setValue(password);
    }

    public void clickLogin() {
        loginButton.shouldBe(visible, enabled);
        try {
            executeJavaScript("arguments[0].click();", loginButton);
        } catch (TimeoutException e) {
            System.out.println("Ignored TimeoutException on login click: " + e.getMessage());
        }
    }

    public void login(String email, String password) {
        setEmail(email);
        setPassword(password);
        clickLogin();
    }

    public void shouldSeeLoginError(String expectedError) {
        $("body").shouldHave(text(expectedError));
    }
}
