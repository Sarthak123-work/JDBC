package com.JDBCbasic;

import java.sql.ResultSet;
import java.sql.Statement;

import com.mysql.jdbc.Connection;

public class GatAllEmployeesbySingleton {
	
	public static void main(String[] args) {
		try {
			Connection con = SingleTonForConnection.getConnection();
			
			String query = "select *from employee";
			
			Statement stmt = con.createStatement();
			
			ResultSet rs = stmt.executeQuery(query);
			
			System.out.println(rs);
			
			while(rs.next()) {
				System.out.println(rs.getInt(1)+" "+" "+rs.getString(2)+" "+rs.getString(3));
			}
			
			con.close();
			
			System.out.println("Data Inserted");
		} catch (Exception e) {
			
		}
	}

}
