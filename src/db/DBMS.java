package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DBMS {

    private static final String URL = "jdbc:mysql://localhost:3307/royal_shoe_store?useSSL=false";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "maleesha2000";
    private static Connection c;
    static{
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection(URL, USERNAME, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void iud(String sql) {
        try {
            Statement s = c.createStatement();
            s.executeUpdate(sql);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static ResultSet search(String sql) {
        try {
            Statement s = c.createStatement();
            ResultSet r = s.executeQuery(sql);
            return r;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}