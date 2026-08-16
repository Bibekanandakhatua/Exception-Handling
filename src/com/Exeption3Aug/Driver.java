package com.Exeption3Aug;

public class Driver {

	public static void main(String[] args) 
	{
		System.out.println("Driver.main()......START");
		
		try {
		
		String name = null;
		
		System.out.println(" The length of the string is " + name.length());
		
		Driver driver = new Driver();
		
		driver.doSomething();
		
		}
		
		catch(NullPointerException e)
		{
			
		System.out.println("Exception : Name is null ");
		
		e.printStackTrace();
		}
		
		System.out.println("Driver.main() END");

	}
	
	private void doSomething()
	{
		System.out.println("Driver.doSomething()....START");
		System.out.println("Driver.doSomething().....doSomething");
		System.out.println("Driver.doSomething().....End");
	}

}
