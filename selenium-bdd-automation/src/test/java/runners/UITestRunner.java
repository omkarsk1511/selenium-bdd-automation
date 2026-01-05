package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features/ui",
        glue = {"stepdefinitions.ui", "hooks"},
        monochrome = true,
        plugin = {
                "pretty",
                "html:reports/ui-report.html"
        }
)
public class UITestRunner extends AbstractTestNGCucumberTests {
}
