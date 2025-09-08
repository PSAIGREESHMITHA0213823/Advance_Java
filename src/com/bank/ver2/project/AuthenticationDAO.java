package com.bank.ver2.project;

import java.util.HashMap;
import java.util.Map;

public class AuthenticationDAO {
	private Map<String,UserDTO> users=new HashMap<>();
	//no parameterized constructor
	public AuthenticationDAO() {
		users.put("ravi", new UserDTO("ravi","ravi","admin"));
		users.put("greeshu", new UserDTO("greeshu","greeshu","admin"));
		users.put("adhi", new UserDTO("adhi","adhi","user"));
		
	}
	//check user name and password correct or not
	public UserDTO login(String username , String password) {
		UserDTO user= users.get(username);
		//if user name is not present
		if(user==null)
		{
			return null;
		}
		//if username is matching
		if(username.equals(user.getUsername())&& password.equals(user.getPassword()))
		{
			return user;
		}
	//if username is not matching
return null;
	}
	public static void main(String[] args) {
		AuthenticationDAO dao=new AuthenticationDAO();
		UserDTO user=dao.login("greeshu","greeshu"); 
		if(user!=null )
			{
			System.out.println("Sucesss");
			System.out.println("Logged in as: " + user.getUsername() + " (Role: " + user.getRole() + ")");
			}
		else System.out.println("Failed");
	}

}
