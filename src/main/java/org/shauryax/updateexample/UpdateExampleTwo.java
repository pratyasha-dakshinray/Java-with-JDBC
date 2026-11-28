
package org.shauryax.updateexample;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class UpdateExampleTwo {

    public static void main(String[] args) {

        Properties properties = new Properties();

        InputStream input = UpdateExampleTwo.class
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
            int id = 5;
            int age = 28;
            String name = "Ayesha";

            String query = "UPDATE student SET NAME = '"+name+"', AGE = "+age+" where id = " + id;

            int rows = stmt.executeUpdate(query);

            System.out.println(rows + " record updated successfully!");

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
