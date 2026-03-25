package com.linkcode.abstractclass;
import java.util.Scanner;

public class Main {
	
  
	public static void main(String[] args) {
		Payment p=null;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Amount to Pay:5000");
		System.out.println("Payment mode");
		System.out.println("1.COD");
		System.out.println("2.UPI");
		System.out.println("3.CreditCard");
		int ch=sc.nextInt();
		switch(ch) {
		case 1-> p=new CashOnDelivery();
		case 2-> p=new UPIPayment();
		case 3-> p=new CreditCard();
		}
		System.out.println("enter amount:");
		double ch1=sc.nextDouble();

		p.pay(ch1);
		
	}
}
