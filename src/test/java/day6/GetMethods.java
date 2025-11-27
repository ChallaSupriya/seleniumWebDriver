package day6;

import org.openqa.selenium.chrome.ChromeDriver;

public class GetMethods {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		
		//get(url)
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		//getTitle()
		System.out.println(driver.getTitle());
		
		//getCurrentUrl()
		System.out.println(driver.getCurrentUrl());
		
		//get pageSource()
		System.out.println(driver.getPageSource());
		
		//get windowid
		System.out.println(driver.getWindowHandle());

	}

}
