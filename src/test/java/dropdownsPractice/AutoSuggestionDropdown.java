package dropdownsPractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggestionDropdown {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.makemytrip.com/");	
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//span[@class='commonModal__close']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//*[@id=\"SW\"]/div[3]/span")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//input[@id=\"fromCity\"]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@id='fromCity']")).sendKeys("HYD");
		Thread.sleep(2000);
		
//	 List<WebElement> citys = driver.findElements(By.xpath("//*[@id=\"react-autowhatever-1\"]/div/ul//li"));
		
//		 String desiredCity = "Hyderabad Begumpet Airport";
		
//		for (WebElement city : citys) {
//			String ele = city.getText();
//			if(ele.equalsIgnoreCase(desiredCity)) {
//				city.click();
//			}else {
//				System.out.println("text not found");
//			}
//			
//		}
		
		
		String desiredCity = "Hyderabad Begumpet Airport";
		//int count=0;
		
		List<WebElement> suggestedOptions=driver.findElements(By.xpath("//ul[@role='listbox']"));
		
//		for (WebElement webElement : suggestedOptions) {
//			
//			System.out.println(webElement.getText());
//		}
		
		for(WebElement opt:suggestedOptions) {
			String currentOption=opt.getText();
			
			if(currentOption.contains(desiredCity)) {
				opt.click();
			//	count++;
				//break;
			}
				else {
				System.out.println("no city found");
				}
				
			}
		}	

	}

