package stepdefinitions.ui;

import org.openqa.selenium.WebDriver;
import io.cucumber.java.en.*;
import pages.LoginPage;
import hooks.Hooks;
import utils.ConfigReader;
import org.testng.Assert;

public class LoginSteps {

    WebDriver driver;
    LoginPage loginPage;

    @Given("user is on login page")
    public void user_is_on_login_page() {

        driver = Hooks.driver;                 // get driver AFTER @Before hook
        loginPage = new LoginPage(driver);     // initialize page object here
        driver.get(ConfigReader.get("url"));
    }

    @When("user enters valid credentials")
    public void user_enters_valid_credentials() {
        loginPage.enterUsername(ConfigReader.get("username"));
        loginPage.enterPassword(ConfigReader.get("password"));
    }

    @And("clicks on login button")
    public void clicks_on_login_button() {
        loginPage.clickLogin();
    }

    @Then("user should be navigated to home page")
    public void user_should_be_navigated_to_home_page() {
        Assert.assertTrue(loginPage.isProductsPageDisplayed(),
                "Login failed: Home page is not displayed");
    }
}
