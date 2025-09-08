package com.jdbc.data;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertData {
public static void main(String[] args) throws ClassNotFoundException, SQLException
{
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306","root","Psr123@#$");
	
	Statement statement=connection.createStatement();	
	//stored values in person table 
	
	statement.executeUpdate("insert into kuppameng.person values(580,'greeshu')");
	connection.close();
	System.out.println("success data is inserted");
			
}

}
