package dropdownsPractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SingleSelectDropdown {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");	
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
//		WebElement courseElement=driver.findElement(By.xpath("//select[@id='course']"));
//		Select coursedropdown = new Select(courseElement);
//		
//		List<WebElement> dropdownOptions= coursedropdown.getOptions();
//		
//		for (WebElement options : dropdownOptions) {
//			System.out.println(options.getText());
//			
//		}
//		
//		coursedropdown.selectByIndex(1);
//		Thread.sleep(3000);
//		
//		coursedropdown.selectByValue("net");
//		Thread.sleep(3000);
//		
//		coursedropdown.selectByVisibleText("Javascript");
//		Thread.sleep(3000);
//		
//		System.out.println(coursedropdown.getFirstSelectedOption().getText());
		
		WebElement ideElement=driver.findElement(By.xpath("//select[@id='ide']"));
		Select idedropdown = new Select(ideElement);
		
		List<WebElement> dropdownOptions= idedropdown.getOptions();
		
		for (WebElement options : dropdownOptions) {
			System.out.println(options.getText());
			
		}
		
		idedropdown.selectByIndex(0);
		Thread.sleep(3000);
		
		idedropdown.selectByValue("ij");
		Thread.sleep(3000);
		
		idedropdown.selectByVisibleText("Visual Studio");
		Thread.sleep(3000);
		
		idedropdown.deselectByValue("ij");
		Thread.sleep(3000);
		
		List<WebElement> selectedOptions=idedropdown.getAllSelectedOptions();
		for (WebElement selectedValues : selectedOptions) {
			System.out.println("selected values " +selectedValues.getText());
			
		}


	}

}
