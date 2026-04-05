package org.example.projectadv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DB {
    public static Connection DBConnection() {
        Connection conn = null;

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            //cmd :SQLPLUS / AS SYSDBA
            //     ALTER USER HR ACCOUNT UNLOCK;
            //      ALTER USER HR IDENTIFIED BY newpassword;
            String url = "jdbc:oracle:thin:HR/HR@localhost:1521/XE";
            String username = "Project";
            String password = "123456";
            conn = DriverManager.getConnection(url,username,password);

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(DB.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(DB.class.getName()).log(Level.SEVERE, null, ex);
        }
        return conn;
    }

}
