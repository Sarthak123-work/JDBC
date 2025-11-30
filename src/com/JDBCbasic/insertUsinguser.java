package com.JDBCbasic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class insertUsinguser {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
				Class.forName("com.mysql.jdbc.Driver");
			
				
				Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch55?useSSL=false","root", "Root@1234");
				
				
				String query = "insert into employee values(?,?,?)";
				
				
				
				PreparedStatement ptst = con.prepareStatement(query);
				
				System.out.println("Enter id:");
				int id = sc.nextInt();
				
				System.out.println("Enter Name:");
				String name = sc.next();
				
				System.out.println("Enter Address:");
				String ad = sc.next();
				
				ptst.setInt(1, id);
				ptst.setString(2, name);
				ptst.setString(3, ad);
				
				ptst.execute();
				
				System.out.println("Data Inserted...!");
				
				con.close();
		} 
		catch (Exception e) {
			System.out.println(e);
		}
		finally {
			
		}
	}

}
