package com.bank.ver2.project;

	import java.util.Scanner;

	public class Main {
	    public static void main(String[] args) {
	        BankController2 bankcontroller = new BankController2();
	        Scanner sc = new Scanner(System.in);
	        AuthenticationDAO  authentication =new AuthenticationDAO();
	        String username=" ";
	        String password=" ";
	        
	        UserDTO user=authentication.login("greeshu", "greeshu");
	        if(user==null)
	        {
	        	System.out.println("Invalid Credentials");
	        	return;
	        	
	        }
	        int choice = 0;

	        // do while loop
	        do {
	        	if(user.getRole().equals("user"))
	        	{
	           userChoice(choice,bankcontroller,sc,username);	            
	        	}
	        	else
	        	{
	        		adminChoice(choice,bankcontroller,sc);
	        	}
	        } while (choice != 4);

	        sc.close();
	    }


	private static void userChoice(int choice, BankController2 bankcontroller, Scanner sc, String username) {
		 System.out.println(" 1.Show Account \n 2.Deposit \n 3.Withdrawn  \n 4.Exit");
         System.out.print("Enter The Choice: ");
         choice = sc.nextInt();

         switch (choice) {
             case 1:
             	bankcontroller.showAccount(username);
                 break;
             case 2:
             	 
	                    //if it is not present it tells to try again
	                    System.out.print("Enter the deposit amount: ");
	                    double depositAmount = sc.nextDouble();
	                    bankcontroller.deposit(username, depositAmount);
	                    break;

             case 3:
             	
                 System.out.print("Enter the withdrawal amount: ");
                 double withdrawAmount = sc.nextDouble();
                 bankcontroller.withdraw(username, withdrawAmount);
                 break;
             case 4:
             	System.out.println("App is exited");
                 break;
             default:
                 System.out.println("Invalid Number, Please Try Again.");
         }

			
		}


	//Methods

		private static void adminChoice(int choice, BankController2 bankcontroller, Scanner sc) {
			System.out.println(" 1.Create Account \n 2.View Account \n 3.Show All Accounts \n 4.Delete Account  \n 5.Exit");
            System.out.print("Enter The Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                	createAccount(bankcontroller, sc);
                	
                    break;
                case 2:
                	showAccount(bankcontroller, sc);
            
	                    break;

                case 3:
                	
                	bankcontroller.printAllAccounts();
                    break;
                    
                case 4:
                	
                	deleteAccount(bankcontroller,sc);
                	break;
                	
                case 5:
                	System.out.println("App is exited");
                    break;
                default:
                    System.out.println("Invalid Number, Please Try Again.");
            }
            
    	}	
			
	


		private static void deleteAccount(BankController2 bankcontroller,Scanner sc) {
			System.out.println("Enter Account Id to Delete:");
        	long id=sc.nextInt();
        	boolean deleted = bankcontroller.deleteAccount(id);
        	if (deleted) {
        		System.out.println("Account deleted successfully.");
        	} else {
        		System.out.println("Account not found.");
        	}
			
			
		}


		private static void showAccount(BankController2 bankcontroller, Scanner sc) {
	       System.out.println("Enter the Username: ");
	        String username=sc.nextLine();
	        bankcontroller.showAccount(username);
	    }
		
		

	    private static void createAccount(BankController2 bankcontroller, Scanner sc) {
	        long id = getValidPositiveId(sc, "Enter the ID for the account: ");
	        sc.nextLine(); // consume newline
	        
	        //if account is present then we will check whether it is duplicate account or not
	        
	        if (bankcontroller.duplicateAccount(id)) {
	            System.out.println("Account ID already exist. Please try again.");
	            id = getValidPositiveId(sc, "Enter the ID for the account: ");
	            sc.nextLine();
	        }
	        String name = getValidName(sc, "Enter the account holder name: ");

	        System.out.print("Enter initial deposit: ");
	        double deposit = sc.nextDouble();
	        sc.nextLine();
	        System.out.println("Enter the unique username:");
	        String username=sc.nextLine();
	        
	        bankcontroller.openAccount(id, name, deposit,username);
	    }
	    
	    
	 // Method to ask again if input is negative
	    public static long getValidPositiveId(Scanner sc, String prompt) {
	        long id;
	        while (true) {
	            System.out.print(prompt);
	            id = sc.nextLong();
	            if (id > 0) {
	                return id;
	            }
	            System.out.println("You entered a invalid Account id. Please try again with a correct account id.");
	        }
	    }
	    
	    
	    
	    public static String getValidName(Scanner sc, String prompt) {
	        String name;
	        while (true) {
	            System.out.print(prompt);
	            name = sc.next();
	            if (name.matches("[a-zA-Z]+")) {
	                return name;
	            } else {
	                System.out.println(" Invalid input. Please enter a valid name (letters only).");
	            }
	        }
	    }

	}



