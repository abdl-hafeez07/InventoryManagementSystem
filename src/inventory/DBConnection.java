/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inventory;

/**
 *
 * @author Abdul Hafeez
 */

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        try {
            Class.forName("oracle.jdbc.OracleDriver");

            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@//localhost:1521/XE",
                "c##abdlhafz",
                "1234"
            );

            System.out.println("Connected Successfully");
            return con;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

