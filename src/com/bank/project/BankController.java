package com.bank.project;

public class BankController {
	private BankAccountDAO dao=new BankAccountDAO();
	
	public void showAccount(long id)
	{
		BankAccountDTO account = dao.getAccout(id);
		System.out.println(account);
	}
	public void createAccount(long id,String name,double deposit)
	{
		BankAccountDTO account= new BankAccountDTO(id,name,deposit);	
		dao.createAccount(account);
	}
	public void deposit(long id, double deposit) {
		
		BankAccountDTO acc=dao.getAccout(id);
		acc.setBalance(acc.getBalance() + deposit);
		dao.updateAccount(acc);
	}
	public void withdraw(long id, double withdraw) {
		

		BankAccountDTO acc=dao.getAccout(id);
		acc.setBalance(acc.getBalance() - withdraw);
		dao.updateAccount(acc);
	}
	public boolean accountExists(long depositId) {
	
		return dao.accountExists(depositId);
	}
	
	public void printAllAccounts() {
	dao.printAllAccounts();
		
	}
	
}
