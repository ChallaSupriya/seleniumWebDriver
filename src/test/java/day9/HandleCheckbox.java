package day9;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleCheckbox {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//check specific checkbox 
		//driver.findElement(By.xpath("//input[@id=\"sunday\"]")).click();
		
		//identify all checkboxes
		List<WebElement> checkboxes=driver.findElements(By.xpath("//*[@class=\"form-check-input\" and @type =\"checkbox\"]"));
		
		//using for loop
	/*	for(int i=0;i<checkboxes.size();i++) 
		{
			checkboxes.get(i).click();
		}
		*/
		
		//using enhanced for loop
		/*for(WebElement checkbox:checkboxes) {
			checkbox.click();
		} */
		
		//select last 3 checkboxes
		//total number of checkboxes-how many checkboxes want to select = starting index
		//7-3 = 4(starting index)
		/*for(int i=4;i<checkboxes.size();i++)
		{
			checkboxes.get(i).click();
		} */
		
		//select first 3 checkboxes
		/*for(int i=0;i<3;i++)
		{
			checkboxes.get(i).click();
		} */
		
		//unselect checkboxes
		for(int i=0;i<3;i++)
		{
			checkboxes.get(i).click();
		}
		Thread.sleep(5000);
		
		for(int i=0;i<checkboxes.size();i++)
		{
			if(checkboxes.get(i).isSelected())
			{
				checkboxes.get(i).click();
			}
		}
		
	
	}

}
