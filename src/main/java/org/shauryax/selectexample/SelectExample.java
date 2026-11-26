package org.shauryax.selectexample;

import java.sql.*;

public class SelectExample {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {

        //1. Load the driver.
        //2. Get the connection.
        //3. Create Statement.
        //4.Execute statement.

        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb","root","pratyasha2610");
        Statement smt =  conn.createStatement();
        ResultSet rs = smt.executeQuery("select * from student");
        while (rs.next()) {
            //Through index
//            int id = rs.getInt(1);
//            String name = rs.getString(2);
//            int age = rs.getInt(3);
//            System.out.println(id + " " + name + " " + age + " ");

              //Through column name
              int id = rs.getInt("ID");
              String name = rs.getString("NAME");
              int age = rs.getInt("AGE");
              System.out.println(id + " " + name + " " + age + " ");
        }


    }
}
