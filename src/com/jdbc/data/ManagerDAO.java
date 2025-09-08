package com.jdbc.data;

import java.util.ArrayList;
import java.util.Iterator;

public class ManagerDAO {
	public static void sendToManager(ArrayList a)
	{
		//size is used how many values present in arraylist
		String names[]=new String[a.size()];
		
			Iterator itr=a.iterator();
			while(itr.hasNext())
			{
				Object obj=itr.next();
				if(obj instanceof String) {
					
				
				String str=(String) obj ;
				System.out.println(str+1);
			}
				else
				{
					System.out.println(obj);
				}
			}
			
	}

	public void sendToManagerTypeSafe(ArrayList<String> nameList) {
		Iterator<String> itr=nameList.iterator();
		while(itr.hasNext()) {
			String str=itr.next();
			System.out.println(str+1);
		}
		
	}
	
	}
