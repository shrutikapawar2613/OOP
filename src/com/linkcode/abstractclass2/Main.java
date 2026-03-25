package com.linkcode.abstractclass2;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

        Hotel h = null;
        Scanner sc = new Scanner(System.in);

        System.out.println("Choose Hotel Type:");
        System.out.println("1. Luxury Hotel");
        System.out.println("2. Budget Hotel");
        System.out.println("3. Resort");

        int ch = sc.nextInt();
        switch (ch) {
        case 1-> h=new Resort();
        case 2-> h=new BudgetHotel();
        case 3-> h=new LuxryHotel();
        }
        System.out.println("Enter booking amount:");
        double amt = sc.nextDouble();

        h.BookRoom(amt); 
}
}
