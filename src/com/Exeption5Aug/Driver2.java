package com.Exeption5Aug;

public class Driver2 {

	public static void main(String[] args) {
		
		Ecom ecom = new Ecom();
		
		try {
			ecom.placeOrder("apple",-2);
		} 
		catch (Exception e) 
		{
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
		System.out.println("Program Ended");

	}

}
