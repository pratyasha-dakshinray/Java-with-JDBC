package org.shauryax.updateexample;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class UpdateExampleOne {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {

        String name = "Aditya Kumar" ;
        int id = 4;
        int age = 30;


        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb","root","pratyasha2610");
        Statement smt =  conn.createStatement();
        String query = "UPDATE student SET NAME = '"+name+"', AGE = "+age+"  Where id =" + id;
        System.out.println("Query = " + query);

        int rs = smt.executeUpdate(query);
        System.out.println(rs + " record updated successfully!");
        System.out.println("Updated records from student where id = " + id);



    }
}

