package com.jdbc.data;
interface Bank{
	void deposit();
	
}
class BankManager{//Helper Class
	static class SBI implements Bank{// it is exposing so that i make this to nested class
		@Override
		public void deposit()
		{
			System.out.println("Amount deposited");
		}
		
	}
	public static SBI getBank()//Helping method
	{
		System.out.println("BANK obj");
		System.out.println(new SBI());
		return new SBI();
		
		
	
	}
}

public class UseAbstraction {

	public static void main(String[] args) {
	//Bank b=new Bank();//can't create obj of bank because it is interface
	Bank bank= BankManager.getBank();
	bank.deposit();
	

	}

}
