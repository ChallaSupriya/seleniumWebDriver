package dropdownsPractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HiddenDropdownDemo2 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
		
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//div[@class='oxd-layout-navigation']//li[2]")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[2]/form[1]/div[1]/div[1]/div[6]/div[1]/div[2]/div[1]/div[1]/div[2]/i[1]")).click();
		//driver.findElement(By.xpath("//span[normalize-space()='Automaton Tester']")).click();
		
		Thread.sleep(2000);
		List<WebElement> dropdownValues = driver.findElements(By.xpath("//div[@role='listbox']"));
		
		String sel="QA Manager";
//		
//		for (WebElement webElement : dropdownValues) {
//			System.out.println(webElement.getText());
//		}
		
		for (WebElement ele : dropdownValues) {
			
			String listele = ele.getText();
			
			if(sel.equals(listele)) {
				
				//new Actions(driver).moveToElement(ele).click(ele).perform();
			ele.click();
			break;
			} 
			
			System.out.println(listele);
		}
		
	//	driver.findElement(By.xpath("//span[normalize-space()='Automaton Tester']")).click();

	}

}
