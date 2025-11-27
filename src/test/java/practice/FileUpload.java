package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FileUpload {

	public static void main(String[] args) throws Throwable {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.foundit.in/upload");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//div[@class='heroSection-buttonContainer_secondaryBtn__text']")).click();
		
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//input[@id='file-upload']")).click();
		
		Thread.sleep(3000);
		driver.executeScript("arguments[0].click();", driver.findElement(By.xpath("//input[@id='file-upload']")));
		
//		Thread.sleep(3000);
//		new Actions(driver).moveToElement(driver.findElement(By.xpath("//input[@id='file-upload']"))).click();
	}

}
