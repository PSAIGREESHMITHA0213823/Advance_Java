package com.bank.project;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BankController bankcontroller = new BankController();
        Scanner sc = new Scanner(System.in);
        int choice;

        // do while loop
        do {
            System.out.println("  1.Create Account \n  2.Show Account \n  3.Deposit \n  4.Withdraw \n  5.Show All Accounts \n  6.Exit");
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
                    long depositId = getValidPositiveId(sc, "Enter the Account ID: ");
                    //Checking whether the account id is present in hashmap or not
                    
                    if (!bankcontroller.accountExists(depositId)) {
                        System.out.println("Account ID does not exist. Please try again.");
                        break;
                    }
                   
          
                    //if it is not present it tells to try again
                    System.out.print("Enter the deposit amount: ");
                    double depositAmount = sc.nextDouble();
                    if(depositAmount < 1000)
                    {
                    	depositAmount=depositAmount-10;
                    	System.out.println("Penality 10 ruppess ");
                    }
                    else
                    {
                    	depositAmount=depositAmount+10;
                    	System.out.println("Bonous 10 ruppess ");
                    }
                    bankcontroller.deposit(depositId, depositAmount);
                    break;
                case 4:
                    long withdrawId = getValidPositiveId(sc, "Enter the Account ID: ");
                    if (!bankcontroller.accountExists(withdrawId)) {
                        System.out.println("Account ID does not exist. Please try again.");
                        break;
                    }
                    System.out.print("Enter the withdrawal amount: ");
                    double withdrawAmount = sc.nextDouble();
                    bankcontroller.withdraw(withdrawId, withdrawAmount);
                    break;
                case 5:
                	bankcontroller.printAllAccounts();
                	break;
                case 6:
                    System.out.println("App is exited");
                    break;
                default:
                    System.out.println("Invalid Number, Please Try Again.");
            }
        } while (choice != 6);

        sc.close();
    }


//Methods

	private static void showAccount(BankController bankcontroller, Scanner sc) {
        long id = getValidPositiveId(sc, "Enter the Account ID: ");
        bankcontroller.showAccount(id);
    }
	
	

    private static void createAccount(BankController bankcontroller, Scanner sc) {
        long id = getValidPositiveId(sc, "Enter the ID for the account: ");
        sc.nextLine(); // consume newline
        
        //if account is present then we will check whether it is duplicate account or not
        
        if (bankcontroller.accountExists(id)) {
        	while(true)
        	{
            System.out.println("Account ID already exist. Please try again.");
            
            createAccount(bankcontroller, sc);
            break;
        	}
     
        }
        else
        {
        String name = getValidName(sc, "Enter the account holder name: ");

        System.out.print("Enter initial deposit: ");
        double deposit = sc.nextDouble();

        bankcontroller.createAccount(id, name, deposit);
        }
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
