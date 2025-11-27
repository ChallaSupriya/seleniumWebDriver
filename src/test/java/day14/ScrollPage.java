package day14;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollPage {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		//1 Scroll down page by pixel number
		//js.executeScript("window.scrollBy(0, 1500)", "");
		//System.out.println(js.executeScript("return window.pageYOffset;")); // 1500
		
		// 2 Scroll till the element displayed
		/*WebElement ele = driver.findElement(By.xpath("//strong[normalize-space()='Community poll']"));
		js.executeScript("arguments[0].scrollIntoView();", ele);
		System.out.println(js.executeScript("return window.pageYOffset;")); //2264
		*/
		
		//3 Scroll till the end of the page
		js.executeScript("window.scrollBy(0, document.body.scrollHeight)");
		System.out.println(js.executeScript("return window.pageYOffset;"));	//2392
		
		Thread.sleep(5000);
		
		//4 Scroll to intial position of the page
		js.executeScript("window.scrollBy(0, -document.body.scrollHeight)");
		
		

	}

}
