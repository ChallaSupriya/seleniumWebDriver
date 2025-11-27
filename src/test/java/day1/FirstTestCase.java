package day1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
/* 
 1) Launch browser (chrome).
 2)open URL https://demo.opencart.com/
 3)validate title should be "Your Store"
 4)close browser
 */
public class FirstTestCase {

	public static void main(String[] args) {
	
		// Launch browser
		//ChromeDriver driver=new ChromeDriver();
		WebDriver driver = new ChromeDriver();
		
		//open URL https://demo.opencart.com/
		driver.get("https://www.zomato.com/");
		
		//validate title should be "Your Store"
		String act_title = driver.getTitle();
		
		if(act_title.equals("Zomato")) {
			System.out.println("Test Passed");
		}
		else {
			System.out.println("test failed");
		}
		
		//close browser
		driver.close();

	}

}
