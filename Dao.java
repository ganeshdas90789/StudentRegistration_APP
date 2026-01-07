package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import com.connect.Connect;

public class Dao {
	
	private Connection conn;
	Scanner sc;
	
	public Dao() throws ClassNotFoundException
	{
		conn=Connect.DataConnect();
		sc=new Scanner(System.in);
	}

	public void insertData() throws SQLException {
		// TODO Auto-generated method stub
		
		
		System.out.println("Enter user id:-");
		int id=sc.nextInt();
		System.out.println("Enter username:-");
		String name=sc.next();
		System.out.println("Enter email:-");
		String email=sc.next();
		
		PreparedStatement stmt=conn.prepareStatement("INSERT INTO user (userid,username,email) VALUES(?,?,?)");
		
		stmt.setInt(1, id);
		stmt.setString(2, name);
		stmt.setString(3, email);
		 int rowInserted=stmt.executeUpdate();
		 
		 if(rowInserted>0)
		 {
			 System.out.println("insert successful");
		 }
		 
		 else
		 {
			 System.out.println("not inserted");
		 }
		
		
	}

	public void viewInfo() throws SQLException {
		// TODO Auto-generated method stub
		PreparedStatement stmt=conn.prepareStatement("SELECT * from user");
		
		ResultSet rs=stmt.executeQuery();
		while(rs.next())
		{
			int id=rs.getInt(1);
			String name=rs.getString(2);
			String email=rs.getString(3);
			
			System.out.println(id + "" + name + " " + "" + email);
		}
		
		
		
	}

	public void update() throws SQLException {
		// TODO Auto-generated method stub
		System.out.println("Enter the id:-");
		int id=sc.nextInt();
		System.out.println("Enter new name:");
		String name=sc.next();
		PreparedStatement stmt=conn.prepareStatement("UPDATE user set username=? WHERE userid=?");
		
		stmt.setString(1, name);
		stmt.setInt(2, id);
		
		int rowUpdated=stmt.executeUpdate();
		if(rowUpdated>0)
		{
			System.out.println("update successfull");
		}
		
	}

}
