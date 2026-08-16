package com.Exeption3Aug;

public class Driver1 {

	public static void main(String[] args) {
		System.out.println("Driver.main()......START");
		
		
		String name = null;
		
		System.out.println(" The length of the string is " + name.length());
		
		Driver1 driver1 = new Driver1();
		
		driver1.doSomething();
		
		System.out.println("Driver.main() END");

	}
	
	private void doSomething()
	{
		System.out.println("Driver.doSomething()....START");
		System.out.println("Driver.doSomething().....doSomething");
		System.out.println("Driver.doSomething().....End");
	}

}
