
package org.shauryax.deleteexample;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class DeleteExampleTwo {

    public static void main(String[] args) {

        Properties properties = new Properties();

        InputStream input = DeleteExampleTwo.class.getClassLoader().getResourceAsStream("application.properties");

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

            Class.forName(properties.getProperty("mysql.driver.name"));


            conn = DriverManager.getConnection(
                    properties.getProperty("mysql.url"),
                    properties.getProperty("mysql.user.name"),
                    properties.getProperty("mysql.user.password")
            );

            stmt = conn.createStatement();

            int id = 0;
            String query = "DELETE FROM student WHERE id =" + id;

            int rows = stmt.executeUpdate(query);

            System.out.println(rows + " record deleted successfully!");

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
