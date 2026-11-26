package org.shauryax.selectexample;

import java.sql.*;
import java.util.Properties;

public class SelectExampleFourth {
    public static void main(String[] args)  {

        Properties properties = new Properties();
        properties.put("mysql.driver.name","java.sql.Driver");
        properties.put("mysql.url","jdbc:mysql://localhost:3306/testdb");
        properties.put("mysql.user.name","root");
        properties.put("mysql.user.pasword","pratyasha2610");

        String driverName = properties.getProperty("mysql.driver.name");
        String url = properties.getProperty("mysql.url");
        String userName = properties.getProperty("mysql.user.name");;
        String passWord = properties.getProperty("mysql.user.pasword");;

        Connection conn= null;
        Statement stmt = null;
        ResultSet rs = null;
        try {
            Class.forName(driverName);
        } catch (ClassNotFoundException e) {
            System.out.println("Error : "+e.getMessage());
            throw new RuntimeException(e);
        }
        try {
            conn = DriverManager.getConnection(url,userName,passWord);
            stmt = conn.createStatement();
            String query = "SELECT * FROM STUDENT";
            rs = stmt.executeQuery(query);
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
