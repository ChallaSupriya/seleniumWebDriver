package day8;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleBrowserWindow {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//*[text()='OrangeHRM, Inc']")).click();
		
		Set<String> windowsIDs = driver.getWindowHandles();
		
		//Approach 1
		/*List<String> windowsList = new ArrayList(windowsIDs);
		
		String parentID=windowsList.get(0);
		String childID=windowsList.get(1);
		
		//switch to child window
		driver.switchTo().window(childID);
		System.out.println(driver.getTitle());
		
		//switch to parent window
		driver.switchTo().window(parentID);
		System.out.println(driver.getTitle());
		*/
		
		//Approach 2
		
		for(String winID:windowsIDs)
		{
			String title=driver.switchTo().window(winID).getTitle();
			
			if(title.equals("Orange HRM"))
			{
				System.out.println(driver.getCurrentUrl());
			}
		}			

	}

}
