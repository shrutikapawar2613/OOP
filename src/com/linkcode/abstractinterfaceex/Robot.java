package com.linkcode.abstractinterfaceex;

 class Robot extends AI implements Machine{

	@Override
	public void work() {
		System.out.println("Robot is doing physical work...");
		
	}

	@Override
	void decide() {
		System.out.println("Robot is making decision using AI.....");
		
	}

	
}
