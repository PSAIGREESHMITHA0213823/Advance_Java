package com.jdbc.empproject;
import java.util.Scanner;

public class EmpMain {

	public static void main(String[] args) {
		
		EmpController emp=new EmpController();
		Scanner sc=new Scanner(System.in);
		int choice;
		do {
			System.out.println("1.Create Account \n 2.Save Account \n 3.Exit");
			System.out.println("Enter the Choice:");
			choice =sc.nextInt();
			switch(choice)
			{
			case 1:
				createAccount(emp,sc);
				break;
			case 2:
				showAccount(emp,sc);
				break;
			case 3:
				listAll();
				break;
			case 4:
				System.out.println("Exit");
				break;
			default:
				System.out.println("Invalid enter again");
			}
			
			}while(choice!=3);
		}





	private static void listAll() {
		EmpController emp=new EmpController();
		emp.listAll();
		
		
	}





	private static void createAccount(EmpController emp, Scanner sc) {
		
		  long id = getValidPositiveId(sc, "Enter Your Employee Id: ");
	        sc.nextLine(); // consume newline
	        
	        //if account is present then we will check whether it is duplicate account or not
	        
	        if (emp.duplicateAccount(id)) {
	            System.out.println("ID already exist. Please try again.");
	            id = getValidPositiveId(sc, "Enter Your Employee Id: ");
	            sc.nextLine();
	        }
	        String name = getValidName(sc, "Enter the your Name: ");

	        System.out.print("Enter Salary: ");
	        double salary = sc.nextDouble();

	        emp.createAccount(id, name, salary);
	    }

	private static String getValidName(Scanner sc, String string) {
		String name;
		while(true)
		{
			 System.out.print(string);
			 name=sc.nextLine();
			 if(name.matches("[a-zA-Z]+"))
			 {
				 return name;
			 }
			 System.out.println("You entered a invalid name. Please try again with a correct account id.");
		}
	}

	private static long getValidPositiveId(Scanner sc, String string) {
		long id;
        while (true) {
            System.out.print(string);
            id = sc.nextLong();
            if (id > 0) {
                return id;
            }
            System.out.println("You entered a invalid id. Please try again with a correct account id.");
        }
	}

	private static void showAccount(EmpController emp, Scanner sc) {
		long id = getValidPositiveId(sc, "Enter Your Employee Id: ");
        sc.nextLine(); 
        emp.showAccount(id);
		


}

	
	}
