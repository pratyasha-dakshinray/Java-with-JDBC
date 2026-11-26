
package org.shauryax.selectexample;

import java.sql.*;

public class SelectExampleThree {
    public static void main(String[] args) {

        String driverName = "com.mysql.cj.jdbc.Driver";
        String url = "jdbc:mysql://localhost:3306/testdb";
        String userName = "root";
        String passWord = "pratyasha2610";

        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            Class.forName(driverName);

        } catch (ClassNotFoundException e) {
            System.out.println("Error : " + e.getMessage());
            throw new RuntimeException(e);
        }

        try {
            conn = DriverManager.getConnection(url, userName, passWord);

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

            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

