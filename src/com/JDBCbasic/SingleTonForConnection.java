package com.JDBCbasic;

import java.sql.DriverManager;
import java.sql.SQLException;

import com.mysql.jdbc.Connection;

public class SingleTonForConnection {
	
	private SingleTonForConnection() {
		
	}
	
	private static Connection con;
	
	public static Connection getConnection() throws SQLException , ClassNotFoundException {
		if(con==null) {
			Class.forName("com.mysql.jdbc.Driver");
			
			con=(Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/batch55?useSSL=false","root", "Root@1234");
		}
		return con;
	}

}
