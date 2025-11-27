package day13;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropAction {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("http://www.dhtmlgoodies.com/scripts/drag-drop-custom/demo-drag-drop-3.html");
		
		Actions act = new Actions(driver);
		
		WebElement seoul = driver.findElement(By.xpath("//div[@id='box5']"));
		WebElement southKorea = driver.findElement(By.xpath("//div[@id='box105']"));
		
		//drag and drop1
		act.dragAndDrop(seoul, southKorea).perform();

	}

}
