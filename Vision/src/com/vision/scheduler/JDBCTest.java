package com.vision.scheduler;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
class JDBCTest{
    public static void main(String args[]) throws SQLException {
        Connection con = null;
        try{
            Class.forName("oracle.jdbc.driver.OracleDriver");
            String dbURL = "jdbc:oracle:thin:@10.179.100.25:1521:vision";
            System.out.println("jdbcurl=" + dbURL);
            String strUserID = "vision";
            String strPassword = "0p3nv1s10n";
            System.out.println("Connecting database......");
            con=DriverManager.getConnection(dbURL,strUserID,strPassword);
            System.out.println("Connected to the database.");
            Statement stmt=con.createStatement();
            System.out.println("Executing query");
            ResultSet rs=stmt.executeQuery("SELECT sysdate FROM DUAL");
            while(rs.next())
                System.out.println(rs.getString("1"));
            con.close();
        }catch(Exception e){ System.out.println(e);}
        finally {
            con.close();
        }
}
}
