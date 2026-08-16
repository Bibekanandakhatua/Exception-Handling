package com.Exeption4Aug;

public class Driver1 {

		public void createUser(String userName,String password) {
			System.out.println("Driver1.createUser()..START");
			String userId;
		try {
			
			userId = userName.substring(0,4) + "123";
			System.out.println("Driver1.createUser()..and generated user id :"+userId+"END");
			System.out.println("Driver1.createUser()...connection with DB");
			
		}
		catch(NullPointerException e){

			System.out.println("User name is null");
			e.printStackTrace();
		}
		catch(ArithmeticException a){
			
			System.out.println("number can not div by zero");
			a.printStackTrace();
		}
		catch(Exception b){
			
			System.out.println("unknow exception....");
			b.printStackTrace();
		}
		
		finally {
			
			System.out.println("Driver1.createUser()...connection with DB");
		}
		
			System.out.println("Driver1.createUser()..END");
	}
		
		
		
}
