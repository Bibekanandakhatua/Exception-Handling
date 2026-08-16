package com.Exeption8Aug.userException;

public class Registration 
{
	public boolean emailRegistration(String userMail) {
		
		System.out.println("Registration.emailRegistration().....START");
		
		boolean status = false;
		boolean isMailReg = false;
		
		if(!isMailReg) {
			System.out.println(" The MailId is not Register ");
			status = true ;
		}
		else 
		{
			System.out.println(" UserMailId is available in db :"+userMail);
			throw new EmailIdAlreadyExistException("User already registered "+userMail);
			
		}
		return status;
	}
	

}
