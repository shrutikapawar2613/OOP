package com.linkcode.abstractclass2;

public class LuxryHotel extends Hotel{

	@Override
	void BookRoom(double amount) {
		System.out.println("Booking Amount:5000");
		System.out.println("LuxryHotel Hotel booked. Amount: " + amount);
	}

}
