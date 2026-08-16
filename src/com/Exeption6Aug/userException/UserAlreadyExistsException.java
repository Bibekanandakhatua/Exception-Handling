package com.Exeption6Aug.userException;

public class UserAlreadyExistsException extends RuntimeException 
{
	
	public UserAlreadyExistsException(String _message) {
		
		super(_message);
	}

}
