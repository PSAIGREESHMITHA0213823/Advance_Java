package com.jdbc.data;

import java.util.ArrayList;
import java.util.Iterator;

public class DemoIterator {
	
 public static void main(String[] args) {
	 ManagerDAO manager=new ManagerDAO();
	//code is for checking iterator cursor and type safety problem
	 //Creating Arryalist it stores any datatypes it cause class cast exception
	 ArrayList a=new ArrayList();
	 //Adding values
	 a.add("greeshu");
	 a.add("raji");
	 a.add("rayudu");
	 a.add(12345);
	 //Creating Iterator 
	 Iterator itr=a.iterator();
	 while(itr.hasNext())//it checks whether values is prsent in arraylist if prsent go inside else leave
	 {
		 System.out.println(itr.next());//Print the value which present in arraylist
	 } 
	 //Calling method
	 manager.sendToManager(a);
	 System.out.println("===================");
	 ArrayList<String> nameList = new ArrayList<>();
	 nameList.add("raji");
	 nameList.add("Greeshu");
	 manager.sendToManagerTypeSafe(nameList);
	
}
}
