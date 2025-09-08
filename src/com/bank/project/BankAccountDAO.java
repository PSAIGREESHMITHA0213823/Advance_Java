package com.bank.project;
import java.util.*;
public class BankAccountDAO {
	private Map<Long,BankAccountDTO> accountMap = new HashMap<>();

	public void createAccount(BankAccountDTO account) {
		//inserting values into HashMap
		accountMap.put(account.getAccountId(), account);
		System.out.println("A new accout is created ");
		
	}

	public BankAccountDTO getAccout(String username) {
		
		
		return accountMap.get(username);
	}

	public void updateAccount(BankAccountDTO acc) {
	accountMap.put(acc.getAccountId(), acc);
	System.out.println("After the deposit New balance :"+acc.getBalance());
		
	}

	public boolean accountExists(long depositId) {
		
		return accountMap.containsKey(depositId);
		
	}

	public void printAllAccounts() {
		if (accountMap.isEmpty()) {
	        System.out.println("No accounts found.");
	        return;
	    }
	    System.out.println("All Bank Accounts:");
	    for (Map.Entry<Long, BankAccountDTO> entry : accountMap.entrySet()) {
	        System.out.println(entry.getKey() + " => " + entry.getValue());
	    }
		
	}

		public BankAccountDTO getAccout(long id) {
			
		return accountMap.get(id);
	}

	

}
