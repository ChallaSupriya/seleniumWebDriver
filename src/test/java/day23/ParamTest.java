package day23;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParamTest {
	
	WebDriver driver;
	
	@Parameters({"browser"})
	@BeforeClass
	void setUp(String br) throws InterruptedException {
		
		switch(br.toLowerCase())
		{
		case "chrome": driver=new ChromeDriver(); break;
		case "edge": driver= new EdgeDriver(); break;
		case "firefox": driver= new FirefoxDriver(); break;
		default: System.out.println("Invalid browser"); return;
		}
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(5000);
	}
	
	@Test(priority=1)
	void testLogo() {
	boolean status =	driver.findElement(By.xpath("//div[@class='orangehrm-login-branding']")).isDisplayed();
	Assert.assertEquals(status, true);
	}

	@Test(priority=2)
	void getTitle() {
	Assert.assertEquals(driver.getTitle(), "OrangeHRM");
	
	}
	
	@Test(priority=3)
	void getURL() {
	Assert.assertEquals(driver.getCurrentUrl(), "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

	}
	
	@AfterClass
	void tearDown() {
	driver.close();
		
	}
}
