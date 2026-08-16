package com.Exeption6Aug.userException;

public class Registration {
	public boolean doRegistration(String _userId) throws UserAlreadyExistsException{
		
		System.out.println("Registration.doRegistration().....START");
		boolean status = false;
		boolean isUserExists = true;
		if(!isUserExists) {
			System.out.println("Registering the user "+_userId);
			status = true;
		}
		else {
			System.out.println(" User is available in db ... "+_userId);
			throw new UserAlreadyExistsException("User already Registered "+_userId);
		}
		return status;
		
	}

}
