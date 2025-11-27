package datePickersPractice;

import java.time.Duration;
import java.time.Month;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DatePickerDemo2 {
	
	//user defined method for converting month from string--->Month
	static Month convertMonth(String month) {
	    HashMap<String, Month> monthMap = new HashMap<String, Month>();

	    monthMap.put("January", Month.JANUARY);
	    monthMap.put("February", Month.FEBRUARY);
	    monthMap.put("March", Month.MARCH);
	    monthMap.put("April", Month.APRIL);
	    monthMap.put("May", Month.MAY);
	    monthMap.put("June", Month.JUNE);
	    monthMap.put("July", Month.JULY);
	    monthMap.put("August", Month.AUGUST);
	    monthMap.put("September", Month.SEPTEMBER);
	    monthMap.put("October", Month.OCTOBER);
	    monthMap.put("November", Month.NOVEMBER);
	    monthMap.put("December", Month.DECEMBER);

	    Month vmonth = monthMap.get(month);

	    if (vmonth == null) {
	        System.out.println("Invalid Month...");
	    }

	    return vmonth;
	}

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//input DOB
		String requiredYear="2021";
		String requiredMonth="Oct";
		String requiredDate="11";
		
		driver.findElement(By.xpath("//input[@id='txtDate']")).click();
		Thread.sleep(3000);
		
		//select year
		WebElement yearDropdown=driver.findElement(By.xpath("//select[@aria-label='Select year']"));
		
		Select yearDrpdwn= new Select(yearDropdown);
		yearDrpdwn.selectByVisibleText(requiredYear);
		
		while(true) {
		//select month
		WebElement monthDrpdwn=driver.findElement(By.xpath("//select[@aria-label='Select month']"));
		Select monthDropdown = new Select(monthDrpdwn);
		monthDropdown.selectByVisibleText(requiredMonth);
		String displayedMonth = monthDropdown.getFirstSelectedOption().getText();
		
		//covert displayed month and required month to month objects
		Month displayedMonth1=convertMonth(displayedMonth);
		Month requiredMonth1=convertMonth(requiredMonth);
		
		//compare two 
		int result= requiredMonth1.compareTo(displayedMonth1);
		
		if (result<0) { //past
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();
		}
		else if(result>0) { //future 
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
		}
		else {
			break;
		}
		
	}
	}
}

