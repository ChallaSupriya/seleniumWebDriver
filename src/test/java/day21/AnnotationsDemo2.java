package day21;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

/*
 1. Login
 2. Search
 3. Adv Search
 4. Logout
 */
public class AnnotationsDemo2 {

	@BeforeClass
	void login() {
		System.out.println("Login....");
	}

	@Test(priority=1)
	void search() {
		System.out.println("search....");
	}

	@Test(priority=2)
	void advancedSearch() {
		System.out.println("advanced search....");
	}

	@AfterClass
	void logout() {
		System.out.println("logout....");
	}

}
