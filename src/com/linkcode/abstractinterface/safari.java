package com.linkcode.abstractinterface;

public class safari implements Browser{

	@Override
	public void search(String msg) {
		System.out.println("Searching "+msg+"safari");
		
	}
}
