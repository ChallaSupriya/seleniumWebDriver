package day13;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SliderDemo {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/");
		driver.manage().window().maximize();
		
		Actions act = new Actions(driver);
		
		WebElement min_Slider = driver.findElement(By.xpath("//div[@id='slider-range']//span[1]"));
		System.out.println("Default Location of slider is" +min_Slider.getLocation());
		act.dragAndDropBy(min_Slider, 100, 249).perform();
		;

	}

}
