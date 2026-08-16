package com.Exeption5Aug;

public class Driver1 {

	public static void main(String[] args) {
		
		Driver driver = new Driver();
		
		try {
			Class.forName("com.Exeption5Aug");
		} 
		catch (ClassNotFoundException e) 
		{
			
			e.printStackTrace();
		}

	}

}
