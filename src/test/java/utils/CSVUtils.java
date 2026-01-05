package utils;

import java.io.*;
import java.util.*;

public class CSVUtils {

    public static List<String[]> readCSV(String file){
        List<String[]> data = new ArrayList<>();
        try(BufferedReader br=new BufferedReader(new FileReader(file))){
            String line;
            while((line=br.readLine())!=null){
                data.add(line.split(","));
            }
        }catch(Exception e){}
        return data;
    }
}
