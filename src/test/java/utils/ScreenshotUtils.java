package utils;

import java.io.File;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

public class ScreenshotUtils {

    public static String takeScreenshot(WebDriver driver, String name){
        try{
            File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            String path = "reports/screenshots/"+name+".png";
            FileUtils.copyFile(src,new File(path));
            return path;
        }catch(Exception e){
            return null;
        }
    }
}
