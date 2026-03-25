package com.linkcode.abstractinterface;

public class Brave implements Browser{

	@Override
	public void search(String msg) {
		System.out.println("Searching "+msg+"brave");
		
	}

}
