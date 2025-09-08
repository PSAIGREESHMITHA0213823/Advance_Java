package com.bank.ver2.project;

public class BankController2 {
	private BankAccountDAO dao=new BankAccountDAO();
		
		public void showAccount(String username)
		{
			BankAccountDTO account = dao.getAccout(username);
			System.out.println(account);
		}
		
		
		public void openAccount(long id,String name,double deposit, String username)
		{
			BankAccountDTO account= new BankAccountDTO(id,name,deposit,username);	
			dao.openAccount(account);
		}
		
		
		
		public void deposit(String username, double deposit) {
			
			BankAccountDTO acc=dao.getAccout(username);
			acc.setBalance(acc.getBalance() + deposit);
			dao.updateAccount(acc);
		}
		public void withdraw(String username, double withdraw) {
			

			BankAccountDTO acc=dao.getAccout(username);
			acc.setBalance(acc.getBalance() - withdraw);
			dao.updateAccount(acc);
		}
		
		
		public boolean accountExists(long depositId) {
		
			return dao.accountExists(depositId);
		}
		
		
		public boolean duplicateAccount(long id) {
			
			return dao.duplicateAccount(id);
		}
		
		
		public void printAllAccounts() {
		dao.printAllAccounts();
			
		}


		public boolean deleteAccount(long id) {
			
			return dao.deleteAccount(id);
			
		}


		public void showMyAccount(String username) {
			
		}
		
	}





