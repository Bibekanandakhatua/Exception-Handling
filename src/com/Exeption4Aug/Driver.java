package com.Exeption4Aug;

public class Driver {

	public static void main(String[] args) {
		
		Driver driver = new Driver();
		driver.doSomething();
	}
	
	public int doSomething(){
		
		try {
			return 10;
		}
		finally {
			return 20;
		}
	}

}
