package com.Exeption6Aug;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Driver {

	public static void main(String[] args) {
		
		try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream("text.txt"));)//Here if you can write the file is automatic close
		//no need to write finally block
		{
			System.out.println("Driver.main()");
		}
		catch(FileNotFoundException e) {
			e.printStackTrace();
			
		}
		catch(IOException e) 
		{
			e.printStackTrace();
			
		}
		
		

	}

}
