package day12;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePickerDemo {
	
	static void selectFullDate(WebDriver driver, String year, String month, String date) {

		while (true) {

			String displayedMonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			String displayedYear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();

			if (displayedMonth.equals(month) && displayedYear.equals(year)) {
				break;
			}
			// driver.findElement(By.xpath("//span[@class='ui-icon
			// ui-icon-circle-triangle-w']")).click();
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
		}

		// select date
		List<WebElement> dates = driver
				.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
		for (WebElement dt : dates) {
			if (dt.getText().equals(date)) {
				dt.click();
				break;
			}
		}
	}

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://jqueryui.com/datepicker/");
		driver.manage().window().maximize();
		
		//switch to frame
		driver.switchTo().frame(0);
		
		//method 1 using send keys
		//driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("03/11/2000");
		
		//method 2 using date picker element
		//expected data
		String year ="2026";
		String month = "March";
		String date ="11";
		
		driver.findElement(By.xpath("//input[@id='datepicker']")).click(); //opens calender
	
		selectFullDate(driver, year,month, date);	
		}
		
}
