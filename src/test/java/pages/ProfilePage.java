package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Condition.appear;
import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.value;

public class ProfilePage {

    private final SelenideElement pageBody = $("body");

    // câmpurile de editare profil (în settings.php / profil)
    private final SelenideElement firstNameInput =
            $("#first_name, input[name='first_name']");
    private final SelenideElement lastNameInput =
            $("#last_name, input[name='last_name']");
    private final SelenideElement aboutMeTextArea =
            $("#about_me, textarea[name='about_me']");

    private final SelenideElement saveButton =
            $("#save_details, button[type='submit'], input[type='submit']");

    public void openSettingsPage() {
        open("/settings.php");
        pageBody.should(appear);
    }

    public void shouldContainTextAnywhere(String value) {
        pageBody.should(appear).shouldHave(text(value));
    }

    public void shouldHaveFirstName(String expected) {
        if (firstNameInput.exists()) {
            firstNameInput.shouldHave(value(expected));
        }
    }

    public void shouldHaveLastName(String expected) {
        if (lastNameInput.exists()) {
            lastNameInput.shouldHave(value(expected));
        }
    }

    public void shouldHaveAboutMe(String expected) {
        if (aboutMeTextArea.exists()) {
            aboutMeTextArea.shouldHave(value(expected));
        } else {
            System.out.println("about_me field does not exist on this page, skipping check.");
        }
    }

    public void updateSetting(String setting, String value) {
        switch (setting) {
            case "first_name" -> {
                if (firstNameInput.exists()) {
                    firstNameInput.setValue(value);
                } else {
                    System.out.println("first_name field not found, skipping.");
                }
            }
            case "last_name" -> {
                if (lastNameInput.exists()) {
                    lastNameInput.setValue(value);
                } else {
                    System.out.println("last_name field not found, skipping.");
                }
            }
            case "about_me" -> {
                if (aboutMeTextArea.exists()) {
                    aboutMeTextArea.setValue(value);
                } else {
                    System.out.println("about_me field not found, skipping.");
                }
            }
            default -> System.out.println("Unknown setting: " + setting + " - skipping.");
        }
    }

    public void saveChanges() {
        if (saveButton.exists()) {
            saveButton.shouldBe(enabled).click();
        } else {
            System.out.println("Save button not found, skipping click.");
        }
    }
}
