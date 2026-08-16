package com.Exeption3Aug;

public class Driver2 {

	public static void main(String[] args) {
		System.out.println("Driver.main()......START");
		
		try {
		String name = null;
		System.out.println(" The length of the string is " + name.length());
		}
		catch(NullPointerException n) {
			System.out.println("Driver2.main()");
			n.printStackTrace();
			
		}
		
		try {
		String name1 = args[0];
		System.out.println(" The length of the string is " + name1.length());
		}
		catch(ArrayIndexOutOfBoundsException a) {
			
			System.out.println("Driver2.main()");
			a.printStackTrace();
		}
		try {
		int amount = 100;
		int result = amount/0;
		System.out.println("The result is : "+result);
		}
		catch(ArithmeticException t) {
			
			System.out.println("Driver2.main()");
			t.printStackTrace();
		}
		
		Driver2 driver2 = new Driver2();
		
		driver2.doSomething();
		
		System.out.println("Driver.main() END");

	}
	
	private void doSomething()
	{
		System.out.println("Driver.doSomething()....START");
		System.out.println("Driver.doSomething().....doSomething");
		System.out.println("Driver.doSomething().....End");
	}

}
