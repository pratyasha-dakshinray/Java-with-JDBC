package org.shauryax.updateexample;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class UpdateExampleOne {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {


        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb","root","pratyasha2610");
        Statement smt =  conn.createStatement();
        int rs = smt.executeUpdate("UPDATE student SET NAME = 'Abhishek', AGE = 25 Where id = 5");
        System.out.println("Updated records from student where id = 5");



    }
}

