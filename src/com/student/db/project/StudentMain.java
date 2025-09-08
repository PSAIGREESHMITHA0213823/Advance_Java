package com.student.db.project;

import java.util.Scanner;

public class StudentMain {
	static StudentController  controller=new  StudentController ();
	static Scanner sc=new Scanner(System.in);
	public static void main(String[] args) {
		saveStudent(sc);
	}
		private static void saveStudent(Scanner sc)
		{
			System.out.println("Enter Id:");
			long id=sc.nextLong();
			sc.nextLine();
			
			System.out.println("Enter Your Name:");
			String name=sc.nextLine();
			
			System.out.println("Enter the EnglishMarks:");
			double english=sc.nextDouble();
			
			System.out.println("Enter the MathsMarks:");
			double math=sc.nextDouble();
			
			StudentDTO dto=new StudentDTO(id,name,english,math);
			controller.save(dto);

		}
		

	

}
