package day14;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExecutorDemo {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		//ChromeDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement inputbox = driver.findElement(By.xpath("//*[@id = \"name\"]"));
		
		//passing the text into input box -- alternate for sendKeys()
		JavascriptExecutor js = (JavascriptExecutor)driver;
		//JavascriptExecutor js = driver;
		js.executeScript("arguments[0].setAttribute('value', 'John')",inputbox);
		
		//clicking on element -- alternate of click()
		WebElement radiobtn=driver.findElement(By.xpath("//*[@id = \"male\"]"));
		js.executeScript("arguments[0].click()",radiobtn);
		

	}

}
