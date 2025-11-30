package com.JDBCbasic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Getallemployees {
	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.jdbc.Driver");
			
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch55?useSSL=false","root", "Root@1234");
			
			String query = "select *from employee";
			
			Statement stmt = con.createStatement();
			
			ResultSet rs = stmt.executeQuery(query);
			
			System.out.println(rs);
			
			while(rs.next()) {
				System.out.println(rs.getInt(1)+" "+" "+rs.getString(3)+" "+rs.getString(2));
			}
			
			con.close();
			
			System.out.println("Data Inserted");
		} catch (Exception e) {
			System.out.println(e);
		}
	}

}
