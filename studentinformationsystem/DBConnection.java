
package com.mycompany.studentinformationsystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
        "jdbc:ucanaccess://G:/NetBeans/StudentInformationSystem/db_SIS.accdb";

    public static Connection getConnection() {
        try {
            Connection conn = DriverManager.getConnection(URL);
            return conn;

        } catch (SQLException e) {
            System.out.println("Database connection failed!");
            e.printStackTrace();
            return null;
        }
    }

    public static void main(String[] args) {

        Connection conn = getConnection();

        if (conn != null) {
            System.out.println("Database connected successfully!");

            try {
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
