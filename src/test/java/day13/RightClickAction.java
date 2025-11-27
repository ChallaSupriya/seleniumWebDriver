package day13;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClickAction {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		driver.get("http://swisnl.github.io/jQuery-contextMenu/demo.html");
		driver.manage().window().maximize();
		
		WebElement button = driver.findElement(By.xpath("//*[text()=\"right click me\"]"));
		
		Actions act = new Actions(driver);
		
		//Right click
		act.contextClick(button).perform();
		
		//click on copy
		driver.findElement(By.xpath("//*[text()=\"Copy\"]")).click();
		
		Thread.sleep(5000);
		
		//close alert box
		driver.switchTo().alert().accept();
		

	}

}
