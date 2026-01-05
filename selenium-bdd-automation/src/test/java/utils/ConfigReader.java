package utils;

import constants.FrameworkConstants;
import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    private static Properties prop;

    public static void loadConfig() {

        try {
            prop = new Properties();

            String env = System.getProperty("env", "dev");

            String filePath;

            switch (env) {
                case "uat":
                    filePath = FrameworkConstants.UAT_CONFIG;
                    break;
                case "prod":
                    filePath = FrameworkConstants.PROD_CONFIG;
                    break;
                default:
                    filePath = FrameworkConstants.DEV_CONFIG;
            }

            FileInputStream fis = new FileInputStream(filePath);
            prop.load(fis);

        } catch (Exception e) {
            throw new RuntimeException("Failed to load config file");
        }
    }

    public static String get(String key) {

        if (prop == null) {
            loadConfig();
        }
        return prop.getProperty(key);
    }
}
