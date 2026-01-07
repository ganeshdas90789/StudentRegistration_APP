package com.service;

import java.sql.SQLException;

import com.dao.Dao;

public class Service {
	
	Dao dao;
	public Service() throws ClassNotFoundException
	{
		dao=new Dao();
	}
	
	public void insert() throws SQLException
	{
		dao.insertData();
	}
	
	public void viewData() throws SQLException
	{
		dao.viewInfo();
	}
	
	public void UpdateDetails() throws SQLException
	{
		dao.update();
	}
	

}
