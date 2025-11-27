package day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPathDemo {

	public static void main(String[] args) throws InterruptedException{
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		//xpath with single attribute
		//driver.findElement(By.xpath("//input[@id='small-searchterms']")).sendKeys("TShirts");
		
		//xpath with multiple attributes
		//driver.findElement(By.xpath("//*[@name='q'][@placeholder='Search store']")).sendKeys("TTT");
		
		//xpath with and, or operators
		//driver.findElement(By.xpath("//*[@name='q' and @placeholder='Search store']")).sendKeys("TTT");
		//driver.findElement(By.xpath("//*[@name='qr' or @placeholder='Search store']")).sendKeys("TTT");
		
		//xpath with inner text -- inner text
		//driver.findElement(By.xpath("//*[text()=' Electronics ']")).click();
		
	   //boolean displayedStatus = driver.findElement(By.xpath("//h2[text() = 'Welcome to our store']")).isDisplayed();
	  //System.out.println(displayedStatus);
	
	  //String value = driver.findElement(By.xpath("//h2[text() = 'Welcome to our store']")).getText();
	 //System.out.println(value);
		
		//xpath with contains
		//driver.findElement(By.xpath("//input[contains(@placeholder, 'Sea')]")).sendKeys("Tshirts");
		
	  //xpath with starts-with
	 //driver.findElement(By.xpath("//input[starts-with(@placeholder, 'Sea')]")).sendKeys("Tshirts");

	 //chained xpath
	 boolean imageStatus = driver.findElement(By.xpath("//div[@class = 'header-logo']/a/img")).isDisplayed();
	 System.out.println(imageStatus);
	 
	}

}
