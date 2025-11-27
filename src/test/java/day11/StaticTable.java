package day11;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTable {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//1. find total number of rows
		int rows = driver.findElements(By.xpath("//table[@name=\"BookTable\"]//tr")).size();
		
		//int rows = driver.findElements(By.tagName("tr")).size(); // can be used when only one table is present in the web page
		
		//System.out.println(rows);
		
		//2. find total columns 
		int columns = driver.findElements(By.xpath("//table[@name=\"BookTable\"]//th")).size();
		//int columns = driver.findElements(By.tagName("th")).size();
		//System.out.println(columns);
		
		//3 Read a specific row and column value
		//String BookName = driver.findElement(By.xpath("//table[@name=\"BookTable\"]//tr[5]//td[1]")).getText();
		//System.out.println(BookName);
		
		//4 read data from all rows and columns
		for(int r=2;r<rows;r++)
		{
			for(int c=1;c<columns;c++)
			{
				String value = driver.findElement(By.xpath("//table[@name=\\\"BookTable\\\"]//tr["+r+"]//td["+c+"]")).getText();
				System.out.println(value+"\t");
			}
			System.out.println();
		}
		
		

	}

}
