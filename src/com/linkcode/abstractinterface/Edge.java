package com.linkcode.abstractinterface;

public class Edge implements Browser{

	@Override
	public void search(String msg) {
		System.out.println("Searching "+msg+"Edge");
		
	}

}
