package com.bank.ver2.project;



public class BankAccountDTO {
	private long accountId;
	private String accountHolder;
	private double balance;
	private String username;
	//Creating Constructor
	public BankAccountDTO(long accountId, String accountHolder, double balance, String usernname) {
		super();
		this.accountId = accountId;
		this.accountHolder = accountHolder;
		this.balance = balance;
		this.username = username;
	}
	public String getUsername() {
		return username;
	}
	public void setUserName(String username) {
		this.username = username;
	}
	
	
	public long  getAccountId() {
		return accountId;
	}
	public void setAccountId(long accountId) {
		this.accountId = accountId;
	}
	public String getAccountHolder() {
		return accountHolder;
	}
	public void setAccountHolder(String accountHolder) {
		this.accountHolder = accountHolder;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	@Override
	public String toString() {
		return "BankAccountDTO [accountId=" + accountId + ", accountHolder=" + accountHolder + ", balance=" + balance
				+ ", userName=" + username + "]";
	}
	

}
