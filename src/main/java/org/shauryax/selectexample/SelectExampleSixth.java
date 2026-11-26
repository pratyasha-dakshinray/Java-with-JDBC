
package org.shauryax.selectexample;

import java.io.IOException;
import java.io.InputStream;
import java.sql.*;
import java.util.Properties;

public class SelectExampleSixth {

    public static void main(String[] args) {

        Properties properties = new Properties();

        InputStream input = SelectExampleSixth.class
                .getClassLoader()
                .getResourceAsStream("application.properties");


        if (input == null) {
            throw new RuntimeException("application.properties file not found!");
        }

        try {
            properties.load(input);

        } catch (IOException e) {
            System.out.println("Error : " + e.getMessage());
            throw new RuntimeException(e);
        }

        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {

            Class.forName(properties.getProperty("mysql.driver.name"));

        } catch (ClassNotFoundException e) {
            System.out.println("Error : " + e.getMessage());
            throw new RuntimeException(e);
        }

        try {

            conn = DriverManager.getConnection(
                    properties.getProperty("mysql.url"),
                    properties.getProperty("mysql.user.name"),
                    properties.getProperty("mysql.user.password")
            );


            stmt = conn.createStatement();


            String query = "SELECT * FROM STUDENT";

            rs = stmt.executeQuery(query);


            while (rs.next()) {

                int id = rs.getInt("ID");
                String name = rs.getString("NAME");
                int age = rs.getInt("AGE");

                System.out.println(
                        "Id " + id + " Name " + name + " Age " + age
                );
            }

        } catch (SQLException e) {
            System.out.println("Error : " + e.getMessage());
            throw new RuntimeException(e);

        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }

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
