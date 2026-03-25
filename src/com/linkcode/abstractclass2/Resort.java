package com.linkcode.abstractclass2;

public class Resort extends Hotel{

	@Override
	void BookRoom(double amount) {
		System.out.println("Booking Amount:6000");
		System.out.println("Resort booked. Amount: " + amount);
	}

}
