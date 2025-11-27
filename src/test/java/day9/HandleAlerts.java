package day9;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleAlerts {

	private static final String Alert = null;

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
		
		//Normal alert with Ok button
		/*driver.findElement(By.xpath("//*[text()=\"Click for JS Alert\"]")).click();
		Thread.sleep(5000);
		Alert myalert = driver.switchTo().alert();
		System.out.println(myalert.getText());
		myalert.accept();
		*/
		
		//Confirmation Alert with Ok and Cancel buttons
		/*driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();
		Thread.sleep(5000);
		//driver.switchTo().alert().accept(); //close alert by using OK button
		driver.switchTo().alert().dismiss(); // close alert by using Cancel button
		*/
		
		//Prompt Alert - have input box
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click();
		Alert myalert = driver.switchTo().alert();
		Thread.sleep(5000);
		myalert.sendKeys("Welcome");
		myalert.accept();

	}

}
