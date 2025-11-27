package day21;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardVsSoftAssertions {
	
	//@Test()
	void test_HardAssertions() {
		System.out.println("testing");
		System.out.println("testing");
		
		Assert.assertEquals(true, false); //hard assertion
		System.out.println("testing");
		System.out.println("testing");
		}
	
	@Test()
	void test_SoftAssertions() {
		System.out.println("testing");
		System.out.println("testing");
		
		SoftAssert sa = new SoftAssert();
		sa.assertEquals(false, true);
		
		System.out.println("testing");
		System.out.println("testing");
		
		sa.assertAll();
		
	}

}
