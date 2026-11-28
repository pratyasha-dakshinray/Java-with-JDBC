package org.shauryax.deleteexample;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DeleteExampleOne {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        int id = 3;

        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb","root","pratyasha2610");
        Statement smt =  conn.createStatement();
        String query = "DELETE FROM student WHERE id =" + id;
        System.out.println("Query : "+ query);
        int rs = smt.executeUpdate(query);
        System.out.println(rs + " record deleted successfully!");
        System.out.println("Deleted records from student where id = " + id );



    }
}

