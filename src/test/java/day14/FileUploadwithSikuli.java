package day14;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.sikuli.script.Screen;

public class FileUploadwithSikuli {

	public static void main(String[] args) throws Throwable {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.ilovepdf.com/pdf_to_word");
		
		driver.findElement(By.xpath("//span[normalize-space()='Select PDF file']")).click();
		
		Screen scr = new Screen();
		
		scr.wait("C:\\Workspace\\Java Programming\\seleniumwebdriver\\Sikuli\\FilePath.PNG",10);
		scr.type("C:\\Workspace\\Java Programming\\seleniumwebdriver\\Sikuli\\FilePath.PNG","C:\\Workspace\\Java Programming\\seleniumwebdriver\\Sikuli\\3 MB PDF.pdf");
		scr.click("C:\\Workspace\\Java Programming\\seleniumwebdriver\\Sikuli\\Open.PNG");
		

	}

}
