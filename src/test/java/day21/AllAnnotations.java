package day21;

import org.testng.annotations.*;

public class AllAnnotations {
	
	@BeforeSuite()
	void bs() {
		System.out.println("This is before suite method");
	}
	
	@AfterSuite()
	void as() {
		System.out.println("This is after suite method");
	}
	
	@BeforeTest()
	void bt() {
		System.out.println("This is before test method");
	}
	
	@AfterTest()
	void at() {
		System.out.println("This is after test method");
	}
	
	@BeforeClass()
	void bc() {
		System.out.println("This is before class method");
	}
	
	@AfterClass()
	void ac() {
		System.out.println("This is after class method");
	}
	
	@Test
	void tm1() {
		System.out.println("This is test method");
	}
	
	@Test
	void tm2() {
		System.out.println("This is test method");
	}

}
