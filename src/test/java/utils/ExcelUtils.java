package utils;

import org.apache.poi.ss.usermodel.*;
import java.io.FileInputStream;

public class ExcelUtils {

    public static String getCellData(String file,String sheet,int row,int col){
        try{
            Workbook wb = WorkbookFactory.create(new FileInputStream(file));
            return wb.getSheet(sheet).getRow(row).getCell(col).toString();
        }catch(Exception e){
            return null;
        }
    }
}
