package com.student.db.project;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;

public class DBconnection {
	static String url="jdbc:mysql://localhost:3306/kuppameng";
	static String user="root";
	static String password="Psr123@#$";
	public static Connection getConnection() throws SQLException
	{
		return DriverManager.getConnection(url, user, password);	}

}
