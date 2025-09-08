package com.jdbc.data;

import java.net.ConnectException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateTable {
	
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306","root","Psr123@#$");
		
		Statement statement=connection.createStatement();
		
		statement.executeUpdate("create database kuppameng");
		//kuppameng is database name
		
		statement.executeUpdate("create table kuppameng.person(id int,name varchar(50))");
		//created person as table 
		connection.close();
		
		System.out.println("Success ===========");
		
	}

}
