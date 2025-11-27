package day6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditionalMethods {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/register");
		driver.manage().window().maximize();

		// isDisplayed
		// WebElement logo =driver.findElement(By.xpath("//img[@alt='nopCommerce demo
		// store']"));
		// System.out.println(logo.isDisplayed());

		// boolean status= driver.findElement(By.xpath("//img[@alt='nopCommerce demo
		// store']")).isDisplayed();
		// System.out.println(status);

		// isEnabled
		//boolean inputStatus = driver.findElement(By.xpath("//*[@name='LastName']")).isEnabled();
		//System.out.println(inputStatus);
		
		//isSelected
		WebElement male_rd = driver.findElement(By.xpath("//input[@id=\"gender-male\"]"));
		WebElement female_rd = driver.findElement(By.xpath("//input[@id = 'gender-female']"));
		
		System.out.println("Before selection");
		System.out.println(male_rd.isSelected()); //false
		System.out.println(female_rd.isSelected()); //false
		
		System.out.println("After selection");
		female_rd.click();
		System.out.println(male_rd.isSelected()); //false
		System.out.println(female_rd.isSelected()); //true

	}

}
