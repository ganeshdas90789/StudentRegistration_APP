package com.menu;

import java.sql.SQLException;
import java.util.Scanner;

import com.service.Service;

public class Menu {
	
	
	
	Scanner sc;
	Service service;
	
	public Menu() throws ClassNotFoundException
	{
		sc=new Scanner(System.in);
		service=new Service();
	}
	
	public void display() throws SQLException
	{
		
		System.out.println("1. View user");
		System.out.println("2. Add user");
		System.out.println("3. update user");
		System.out.println("4. delete user");
		System.out.println("5. exit");
		System.out.println("Enter your choice:-");
		int choice=sc.nextInt();
		
		switch (choice) 
		
		{
		case 1:
			service.viewData();
		   break;
		case 2:
			
			service.insert();
			break;
		case 3:
			service.UpdateDetails();
			break;
		case 5:
			System.exit(0);

		default:
			break;
		}
		
	}
	

}
