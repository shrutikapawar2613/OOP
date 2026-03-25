package com.linkcode.abstractinterface;

public class Chrome implements Browser{

	@Override
	public void search(String msg) {
		System.out.println("Searching "+msg+"chrome");
		
	}

}
