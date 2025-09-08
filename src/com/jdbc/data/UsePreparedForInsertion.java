package com.jdbc.data;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class UsePreparedForInsertion {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/kuppameng","root","Psr123@#$");
		
		Statement statement=connection.createStatement();
		
		String sql = "insert into person values(?,?)";
		//ps provides setters statements we insert values into table 
		//it always starts with index 1
		PreparedStatement ps=connection.prepareStatement(sql);
		ps.setInt(1, 590);//1st column so 1
		ps.setString(2, "rajesh");
		ps.executeUpdate();
		
		connection.close();
		System.out.println("Inserted");
		
		
		

	}

}
