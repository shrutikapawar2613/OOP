package com.linkcode.abstraction;

public class ATMimpke extends ATM{
	double balance=500;
	
	public void withdraw(double amount) {
		if(this.balance>amount) {
			this.balance-=amount;
			checkBalance();
		}else {
			System.out.println("Insufficient balance");
		}
	}
		public void deposit(double amount) {
			balance+=amount;
			System.out.println("Amount deposited"+amount);
			checkBalance();
		}
			public void checkBalance() {
				System.out.println("Available balance:"+this.balance);
			
		
	}
}
