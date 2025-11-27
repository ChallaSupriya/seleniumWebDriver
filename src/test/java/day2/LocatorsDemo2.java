package day2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsDemo2 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		
		//name
		//driver.findElement(By.name("q")).sendKeys("mac");
		
		//id
	   
		//LinkText
		//driver.findElement(By.linkText("Mobiles")).click();	
		//driver.findElement(By.partialLinkText("bile")).click();

		//className
	 //System.out.println("elements size is:"+driver.findElement(By.xpath("//div[@class='_38VF5e']")).getSize());   ////div[@class='_38VF5e']

		List<WebElement> elelist = driver.findElements(By.className("_38VF5e"));
		
		System.out.println("elements size is:"+elelist.size());
		
		for (WebElement webElement : elelist) {
			System.out.println("element text is: "+webElement.getText());
		}
	}

}
