
package org.shauryax.insertexample;

import java.io.IOException;
import java.io.InputStream;
import java.sql.*;
import java.util.Properties;

public class InsertExampleTwo {

    public static void main(String[] args) {

        int id = 3;
        int age = 25;
        String name = "Suraj";

        Properties properties = new Properties();

        InputStream input = InsertExampleTwo.class
                .getClassLoader()
                .getResourceAsStream("application.properties");

        // 1. Load properties file
        if (input == null) {
            throw new RuntimeException("application.properties file not found!");
        }

        try {
            properties.load(input);

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
            throw new RuntimeException(e);
        }

        Connection conn = null;
        Statement stmt = null;

        try {
            // 2. Load the driver
            Class.forName(properties.getProperty("mysql.driver.name"));

            // 3. Establish connection
            conn = DriverManager.getConnection(
                    properties.getProperty("mysql.url"),
                    properties.getProperty("mysql.user.name"),
                    properties.getProperty("mysql.user.password")
            );

            stmt = conn.createStatement();

            String query = "INSERT INTO student (ID, NAME, AGE) " +
                    "VALUES ("+id+" ,'"+name+"' , "+age+")";

            int rows = stmt.executeUpdate(query);

            System.out.println(rows + " record inserted successfully!");

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error: " + e.getMessage());
            throw new RuntimeException(e);

        } finally {

            try {
                if (stmt != null) {
                    stmt.close();
                }

                if (conn != null) {
                    conn.close();
                }

                if (input != null) {
                    input.close();
                }

            } catch (SQLException | IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
