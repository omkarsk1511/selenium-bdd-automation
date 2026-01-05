package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class LoginPage {

    private WebDriver driver;

    // Locators
    private By username = By.id("user-name");
    private By password = By.id("password");
    private By loginButton = By.id("login-button");
    private By productsTitle = By.className("title");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterUsername(String user) {
        WaitUtils.waitForVisible(driver, username, 10).sendKeys(user);
    }

    public void enterPassword(String pass) {
        WaitUtils.waitForVisible(driver, password, 10).sendKeys(pass);
    }

    public void clickLogin() {
        WaitUtils.waitForClickable(driver, loginButton, 10);
        driver.findElement(loginButton).click();
    }

    public boolean isProductsPageDisplayed() {
        return WaitUtils.waitForVisible(driver, productsTitle, 10).isDisplayed();
    }
}
