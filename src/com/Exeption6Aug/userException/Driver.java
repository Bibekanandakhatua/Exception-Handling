package com.Exeption6Aug.userException;

public class Driver {

	public static void main(String[] args) {
		
		Registration registration = new Registration();
		try {
		registration.doRegistration("Test12344");
		}
		catch (UserAlreadyExistsException e) {
			e.printStackTrace();
		}

	}

}
