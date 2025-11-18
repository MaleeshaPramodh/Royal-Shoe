/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

/**
 *
 * @author MALEESHA
 */
public class backupRestoreCode {
    public String backupDB(String path){
        String msg = null;
        
        try {
            Runtime runtime = Runtime.getRuntime();
            Process p = runtime.exec("C:\\Program Files\\MySQL\\MySQL Server 8.0\\bin\\mysqldump.exe -uroot -pmaleesha2000 --port=3307 --add-drop-database -B"
                    + " royal_shoe_store -r "+ path);
            
            int processComplete = p.waitFor();
            System.out.println("Process Done"+processComplete);
            msg = "Success";
        } catch (Exception e) {
            e.printStackTrace();
            msg = "Error"+e.getMessage();
        }
        
        
        return msg;
}
    
    public String restoreDB(String path){
        String msg = null;
        
        try {
            Runtime runtime = Runtime.getRuntime();
            String[] restoreCmd = new String[]{"C:\\Program Files\\MySQL\\MySQL Server 8.0\\bin\\mysql.exe",
                    "--user=root",
                    "--password=maleesha2000",
                    "--port=3307",
                    "-e",
                    " source "+ path};
            Process p = runtime.exec(restoreCmd);
            int processComplete = p.waitFor();
            System.out.println("Restore Process Done"+processComplete);
            msg = "Success";
        } catch (Exception e) {
            e.printStackTrace();
            msg = "Error"+e.getMessage();
        }
        
        
        return msg;
}
}
