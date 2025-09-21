package com.lms.database;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class databaseconnection {
	public static Connection conn;
	
	private static Connection createconn() throws ClassNotFoundException,SQLException{
		Class.forName("com.mysql.cj.jdbc.Driver");
		conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/project(a)","root","Darshu@20");
		
		System.out.println("Database connection created successfully.");
		return conn;
	}
	
	public static Connection getConnection() throws ClassNotFoundException , SQLException{
		if(conn==null) {
			return createconn();
			
			
		}
		return conn;
		
	}

}
