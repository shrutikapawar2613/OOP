package com.linkcode.abstractinterface;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter word to search.......");
		String word=sc.next();
		Browser b=null;
		System.out.println("1.chrome\n2.safari\n3.Edge\n4.Brave");
		System.out.println("enter your choice:");
		int ch=sc.nextInt();
		
		switch(ch) {
		case 1-> b=new Chrome();
		case 2-> b=new safari();
		case 3-> b=new Edge();
		case 4-> b=new Brave();
		default ->System.out.println("Invalid choice");
		}
		if(b!=null) {
			b.search(word);
		
		}
	}

}
