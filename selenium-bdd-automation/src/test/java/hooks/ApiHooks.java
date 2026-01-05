package hooks;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import utils.ConfigReader;
import utils.LoggerUtils;

public class ApiHooks {

    @Before("@api")
    public void beforeApiScenario() {

        ConfigReader.loadConfig();    // Load dev / uat / prod properties
        LoggerUtils.info("========== API SCENARIO STARTED ==========");
    }

    @After("@api")
    public void afterApiScenario() {

        LoggerUtils.info("========== API SCENARIO COMPLETED ==========");
    }
}
