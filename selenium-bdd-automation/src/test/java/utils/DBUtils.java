package utils;

import java.sql.*;

public class DBUtils {

    public static ResultSet executeQuery(String query){
        try{
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/test","root","root");
            Statement st = con.createStatement();
            return st.executeQuery(query);
        }catch(Exception e){
            return null;
        }
    }
}
