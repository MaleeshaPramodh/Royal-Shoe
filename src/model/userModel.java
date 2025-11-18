/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Date;
import javax.swing.table.DefaultTableModel;
import logger.royalShoes;
import org.apache.log4j.Logger;

/**
 *
 * @author MALEESHA
 */
public class userModel {
    Connection conn;
    private int comboId;
    static Logger log = Logger.getLogger(userModel.class.getName()); 
    public userModel(){
    conn = db.db_connection.getConnection();
    }
    
    public String login(String username, String password) {
        String msg = "";
    
    String query = "SELECT * FROM login WHERE username = '"+username+"' and password = '"+password+"'"; // Login
    
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            String name = "";
            
            while (rs.next()) {                
                name = rs.getString("username");
            }
            if (!name.equals("")) {
                return "Welcome," + name;
                
            } else {
                msg = "invalid name or password";
            }
        } catch (Exception e) {
          //  e.printStackTrace();
            msg = "Error" + e.getMessage();
            log.debug(e.getMessage());
        }
        return msg;
    }
}
    

    
   
