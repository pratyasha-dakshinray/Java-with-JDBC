package org.shauryax.deleteexample;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DeleteExampleOne {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {


        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb","root","pratyasha2610");
        Statement smt =  conn.createStatement();
        int rs = smt.executeUpdate("DELETE FROM student WHERE id = 6");
        System.out.println("Deleted records from student where id = 6");



    }
}

