package org.shauryax.selectexample;

import java.sql.*;

public class SelectExampleOne {
    public static void main(String[] args)  {

        //1. load the driver
        //2. get the connection
        //3. create statement
        //4. execute the statement

        Connection conn= null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            Class.forName("java.sql.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("Error : "+e.getMessage());
            throw new RuntimeException(e);
        }
        try {
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb","root","root");
            stmt = conn.createStatement();
            rs = stmt.executeQuery("SELECT * FROM STUDENT");
            while(rs.next()){
                int id = rs.getInt("ID");
                String name =   rs.getString("NAME");
                int age  =    rs.getInt("AGE");
                System.out.println("Id "+ id + "  Name "+ name + " age "+ age);
            }
        } catch (SQLException e) {
            System.out.println("Error : "+e.getMessage());
            throw new RuntimeException(e);
        }finally {
            try {
                if(rs!=null){
                    rs.close();
                }
                if(stmt!=null){
                    stmt.close();
                }
                if(conn!=null){
                    conn.close();
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }

        }
    }
}
