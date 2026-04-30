package com.generic.databaseUtility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import com.mysql.jdbc.Driver;


public class DataBaseUtility {
	
	Connection con;
	
	public void getDbconnection(String url , String username , String password) {
		
		try {
			Driver driver = new Driver();
			DriverManager.registerDriver(driver);
			con = DriverManager.getConnection(url, username, password);
			
		} catch (Exception e) {
			
		}
	}
	
	public void getDbconnection() {
		
		try {
			Driver driver = new Driver();
			DriverManager.registerDriver(driver);
			con = DriverManager.getConnection("JDBC:mysql://localhost:3306/test", "root", "root");
			
		} catch (Exception e) {
			
		}
	}
	
	public void closeDbconnection() {
		
		try {
			con.close();
			
		} catch (Exception e) {
			
		}
	}
	
	public ResultSet ExecuteQuery(String query) {
		
		 ResultSet result = null;
		try {
			Statement st = con.createStatement();
			result = st.executeQuery(query);
			
		} catch (Exception e) {
			
		}
		return result;
	}
	
	public int ExecuteUpdate(String query) {
		
		 int result = 0;
		try {
			Statement st = con.createStatement();
			result = st.executeUpdate(query);
			
		} catch (Exception e) {
			
		}
		return result;
	}


}
