package com.linkcode.abstraction;

public class Main {

	public static void main(String[]args) {
		ATM atm=new ATMimpke();
		atm.withdraw(300);
		
		atm.deposit(300);
	}
}
