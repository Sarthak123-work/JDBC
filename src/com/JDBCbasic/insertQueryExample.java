package com.JDBCbasic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.SQLException;

public class insertQueryExample {
	
	public static void main(String[] args) {
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
			
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch55?useSSL=false","root", "Root@1234");
			
			String query = "insert into employee values(101,'Viraj','Shirdi')";
			
			Statement stmt = con.createStatement();
			
			stmt.execute(query);
			
			con.close();
			
			System.out.println("Data inserted");
			
			
			
		} catch (Exception e) {
			System.out.println(e);
		
		}
	}

}
