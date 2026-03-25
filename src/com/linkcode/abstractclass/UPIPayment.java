package com.linkcode.abstractclass;

public class UPIPayment extends Payment{

	@Override
	void pay(double amount) {
		System.out.println("Amount to Pay:5000");
		System.out.println("Payment done by UPI");
	}

}
