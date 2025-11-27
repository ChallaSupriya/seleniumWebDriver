package day20;

import org.testng.annotations.Test;

public class FirstTestCase {
	
	/*
	 1. Open appln
	 2. Login 
	 3. Logout
	 */
	@Test(priority=1)
	void open()
	{
		System.out.println("Opening application....");
	}
	
	@Test(priority=2)
	void login()
	{
		System.out.println("Login to application....");
	}
	
	@Test(priority=3)
	void logout()
	{
		System.out.println("Logout from application....");
	}

}
