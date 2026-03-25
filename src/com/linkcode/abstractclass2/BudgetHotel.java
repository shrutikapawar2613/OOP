package com.linkcode.abstractclass2;

public class BudgetHotel extends Hotel{

	@Override
	void BookRoom(double amount) {
		System.out.println("Booking Amount:4000");
		System.out.println("Budget Hotel booked. Amount: " + amount);
	}

}
