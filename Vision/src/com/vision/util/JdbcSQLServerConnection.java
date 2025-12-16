package com.vision.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JdbcSQLServerConnection {
		public void dbConnect(String db_connect_string,
	            String db_userid,
	            String db_password)
	   {
	      try {
	         Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
	         Connection conn = DriverManager.getConnection(db_connect_string,
	                  db_userid, db_password);
	         System.out.println("connected");
	         Statement statement = conn.createStatement();
	         String queryString = "select * from error_codes where error_type = 3";
	         ResultSet rs = statement.executeQuery(queryString);
	         while (rs.next()) {
	            System.out.println(rs.getString(1)+" - "+rs.getString(2));
	            System.out.println();
	         }
	      } catch (Exception e) {
	         e.printStackTrace();
	      }
	   }
	   public static void main(String[] args)
	   {
		   JdbcSQLServerConnection connServer = new JdbcSQLServerConnection();
	      connServer.dbConnect("jdbc:sqlserver://10.16.1.100\\VISION:1433;databaseName=VISION", "sa","Sunoida123");
	   }		
}
