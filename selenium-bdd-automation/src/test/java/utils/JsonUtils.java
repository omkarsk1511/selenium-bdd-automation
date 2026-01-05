package utils;

import java.nio.file.*;
import org.json.JSONObject;

public class JsonUtils {

    public static String getValue(String file,String key){
        try{
            String content = new String(Files.readAllBytes(Paths.get(file)));
            JSONObject json = new JSONObject(content);
            return json.getString(key);
        }catch(Exception e){
            return null;
        }
    }
}
