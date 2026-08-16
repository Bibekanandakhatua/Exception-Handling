package com.Exeption6Aug;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Driver1 {

	public static void main(String[] args) {
		try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream("text.txt"));)
		{
			System.out.println("Driver.main()");
		}
		catch(ArithmeticException | NullPointerException | IOException e) //instead of many catch block you can write like this 
		{
			e.printStackTrace();
			
		}
		
	}

}
