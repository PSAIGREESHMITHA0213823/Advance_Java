package com.jdbc.data;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class RetriveData {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/kuppameng","root","Psr123@#$");
		
		Statement statement=connection.createStatement();
		
		ResultSet set=statement.executeQuery("Select * from person");
		while(set.next())
		{
			System.out.println(set.getInt(1)+"|"+set.getString(2));
		}
		connection.close();
		
	}

}
