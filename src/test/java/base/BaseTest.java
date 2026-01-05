package base;

import org.openqa.selenium.WebDriver;
import utils.DriverFactory;

public class BaseTest {

    protected WebDriver getDriver() {
        return DriverFactory.getDriver();
    }
}
