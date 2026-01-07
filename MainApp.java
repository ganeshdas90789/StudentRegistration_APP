package com.Main;

import java.sql.SQLException;

import com.menu.Menu;

public class MainApp {
	
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		
		Menu menu=new Menu();
		menu.display();
		
	}

}
