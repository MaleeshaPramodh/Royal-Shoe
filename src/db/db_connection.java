package db;

import java.sql.Connection;
import java.sql.DriverManager;


public class db_connection {

    private static Connection conn;

    public static Connection getConnection() {

        if (conn == null) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                
                conn = DriverManager.getConnection("jdbc:mysql://localhost:3307/royal_shoe_store?allowPublicKeyRetrieval=true&useSSL=false", "root", "maleesha2000");
                
            } catch (Exception ex) {
                ex.printStackTrace();
            }

        }
        return conn;
    }
    
    public static void main(String[] args) {
        try {
            System.out.println(getConnection().getCatalog());
        } catch (Exception ex) {
           ex.printStackTrace();
        }
    }

}

