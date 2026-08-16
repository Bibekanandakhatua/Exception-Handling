package com.Exeption5Aug;

public class Ecom
{
	String item;
	int qty;
	public String placeOrder(String item,int qty) throws Exception
	{
		System.out.println("Ecom.createUser()...START");
		
		
		item = item+ "123";
		System.out.println("Driver1.createUser()..and generated user id :"+item);
		try {
			
		qty=qty;
		if(qty>0) {
		System.out.println("Driver1.createUser()..and generated user id :"+qty);
			}
		else {
			throw new Exception(); 
		}
		}
		
		catch(ArithmeticException a) {
			System.out.println("The qty is negative :");
			
			a.printStackTrace();
		}
		return item;
			
	}
}
