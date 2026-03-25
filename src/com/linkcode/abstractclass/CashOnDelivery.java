package com.linkcode.abstractclass;

public class CashOnDelivery extends Payment{

	@Override
	void pay(double amount) {
		System.out.println("Amount to pay:5000");
		System.out.println("Payment Method COD");
	}

}
