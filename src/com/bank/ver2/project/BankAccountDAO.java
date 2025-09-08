package com.bank.ver2.project;


import java.util.*;
import java.util.Map.Entry;
public class BankAccountDAO {
	private Map<String,BankAccountDTO> accountMap = new HashMap<>();

	public void openAccount(BankAccountDTO account) {
		//inserting values into HashMap
		accountMap.put(account.getUsername(), account);
		System.out.println("A new accout is created ");
		
	}

	public BankAccountDTO getAccout(String username) {
		
		
		return accountMap.get(username);
	}

	public void updateAccount(BankAccountDTO acc) {
	accountMap.put(acc.getUsername(), acc);
	System.out.println("After the deposit New balance :"+acc.getBalance());
		
	}

	public boolean accountExists(long depositId) {
		return accountMap.containsKey(depositId);
		
	}

	public boolean duplicateAccount(long id) {
		
		return accountMap.containsKey(id);
	}

	public void printAllAccounts() {
		if (accountMap.isEmpty()) {
	        System.out.println("No accounts found.");
	        return;
	    }
	    System.out.println("All Bank Accounts:");
	    for (Entry<String, BankAccountDTO> entry : accountMap.entrySet()) {
	        System.out.println(entry.getKey() + " => " + entry.getValue());
	    }
		
	}
	public boolean deleteAccount(long id) {
		if (accountMap.containsKey(id)) {
			accountMap.remove(id);
			       return true;
		}
		else
			{
				return false;
			}
			
	}
	
	

}
