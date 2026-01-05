package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import utils.ConfigReader;
import utils.DriverFactory;
import utils.LoggerUtils;

public class Hooks {

    public static WebDriver driver;

    @Before("@ui")
    public void setUpUI() {

        LoggerUtils.info("Starting UI Scenario");
        ConfigReader.get("url");   // load env config
        driver = DriverFactory.initDriver(ConfigReader.get("browser"));
    }

    @After("@ui")
    public void tearDownUI() {

        DriverFactory.quitDriver();   // centralized browser quit
        LoggerUtils.info("UI Scenario Completed");
    }
}
