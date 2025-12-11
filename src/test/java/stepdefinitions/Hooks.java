package stepdefinitions;

import com.codeborne.selenide.Configuration;
import io.cucumber.java.After;
import io.cucumber.java.Before;

import static com.codeborne.selenide.Selenide.closeWebDriver;

public class Hooks {

    @Before
    public void setUp() {
        Configuration.baseUrl = "https://test.hapifyme.com";
        Configuration.browser = "chrome";
        Configuration.timeout = 20000;
        Configuration.pageLoadStrategy = "eager";
        Configuration.browserSize = "1920x1080";
        Configuration.holdBrowserOpen = false;
        Configuration.screenshots = true;
        Configuration.savePageSource = true;
    }

    @After
    public void tearDown() {
        closeWebDriver();
    }
}
