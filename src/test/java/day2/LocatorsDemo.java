package day2;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsDemo {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		
		//name
		//driver.findElement(By.name("q")).sendKeys("mac");
		
		//id
	   
		//LinkText
		//driver.findElement(By.linkText("Mobiles")).click();	
		//driver.findElement(By.partialLinkText("bile")).click();

		//className
	 driver.findElement(By.className("_2GaeWJ")).click();
	
	}

}
