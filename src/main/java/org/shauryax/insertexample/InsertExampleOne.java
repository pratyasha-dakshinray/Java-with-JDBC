package org.shauryax.insertexample;

import java.sql.*;

public class InsertExampleOne {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {

        //1. Load the driver.
        //2. Get the connection.
        //3. Create Statement.
        //4.Execute statement.

        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb","root","pratyasha2610");
        Statement smt =  conn.createStatement();
        int rs = smt.executeUpdate("INSERT INTO student (ID, NAME, AGE) " +
                "VALUES (7, 'Abhishek', 25)");
        System.out.println("Inserted records from student where id = 7");



    }
}

