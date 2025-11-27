package dropdownsPractice;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HiddenDropdown {

	public static void main(String[] args) throws InterruptedException, AWTException {
		
		String URL="https://mubadaladev05.crm.dynamics.com/main.aspx?appid=7fc70ad3-fe56-ee11-be6e-00224823fa71&pagetype=entityrecord&etn=contact&formid=fe53d9e3-f57d-4280-9f02-b8c1be0fe803&cmdbar=true";
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(URL);	
		
		Thread.sleep(2000);
		JavascriptExecutor js = (JavascriptExecutor)driver;
	
		
		driver.findElement(By.cssSelector("#i0116")).sendKeys("Supriya.Challa@mazikglobal.com");
		Thread.sleep(1000);
		js.executeScript("arguments[0].click();", driver.findElement(By.xpath("//input[@id='idSIButton9']")));
		
		Thread.sleep(3000);
		driver.findElement(By.cssSelector("#i0118")).sendKeys("September@001376");
		Thread.sleep(5000);
		js.executeScript("arguments[0].click();", driver.findElement(By.xpath("//input[@type='submit']")));

		Thread.sleep(20000);
		WebElement Yesbutton = driver.findElement(By.cssSelector("input[type='submit']"));
		if (Yesbutton.isDisplayed() && Yesbutton.isEnabled()) {
			//Yesbutton.click();
			driver.findElement(By.xpath("//input[@type='submit']")).sendKeys(Keys.ENTER);
		} else {
		    System.out.println("Element is not interactable");
		}

		Thread.sleep(30000);
		
		driver.findElement(By.xpath("//*[@id=\"id-fe53d9e3-f57d-4280-9f02-b8c1be0fe803-94-mzktech_residencytype3ef39988-22bb-4f0b-bbbe-64b5a3748aee-mzktech_residencytype.fieldControl-pcf-container-id\"]/div/div/div/div/div/button[1]")).click();
		
		//driver.findElement(By.xpath("//button[@aria-label='Residency Type']")).sendKeys(Keys.ARROW_DOWN,Keys.ENTER);
	
		Thread.sleep(2000);
		
		
//		new Actions(driver).moveToElement(driver.findElement(By.xpath("(//*[@class='___vkekpp0 fjwcw2a']//div)[2]"))).click().perform();

//		String re="Non-Resident";
//		
//		 WebElement residency = driver.findElement(By.xpath("(//*[@class='___vkekpp0 fjwcw2a']//div//text())[2]"));
//		
//		if (re.equals(residency.getText())) {
//			new Actions(driver).moveToElement(driver.findElement(By.xpath("(//*[@class='___vkekpp0 fjwcw2a']//div)[2]"))).click().perform();
//		} else {
//
//			System.out.println("element not found...!");
//		}
		
		//*[@class='___vkekpp0 fjwcw2a']//div//text()
		//*[text()='Non-Resident']
		
	//	(//*[@class='___vkekpp0 fjwcw2a']//div)[2]
		
		
//		Robot robot = new Robot();
//		robot.keyPress(KeyEvent.VK_PAGE_DOWN);
//		robot.delay(200);
//		robot.keyRelease(KeyEvent.VK_PAGE_DOWN);
//		robot.delay(200);
//		robot.keyPress(KeyEvent.VK_ENTER);
//		robot.delay(200);
//		robot.keyRelease(KeyEvent.VK_ENTER);
		
		
		//driver.findElement(By.xpath("//div[@id='fluent-option33']")).click();
		//driver.findElement(By.cssSelector("#fluent-option33")).click();
		
		
//		 WebElement newbutton = driver.findElement(By.xpath("//button[@id='contact|NoRelationship|HomePageGrid|mzktech.contact.Button9.Button.mzk.contact.CustomNew.Button24-button']"));
//
//		Actions act = new Actions(driver);
//		
//		if (newbutton.isDisplayed() && newbutton.isEnabled()) {
//			act.moveToElement(newbutton).click().perform();
//		} else {
//		    System.out.println("Element is not interactable");
//		}
		
		
	//	driver.navigate().to("https://mubadaladev05.crm.dynamics.com/main.aspx?appid=7fc70ad3-fe56-ee11-be6e-00224823fa71&pagetype=entitylist&etn=contact&viewid=51d60a72-66d3-e711-9408-d4bed99713c7&viewType=1039");
		
		//Thread.sleep(20000);
		
//		Robot robot = new Robot();
//		for (int i = 0; i < 7; i++) {
//			robot.keyPress(KeyEvent.VK_TAB);
//			robot.delay(200);
//			robot.keyRelease(KeyEvent.VK_CONTROL);
//			
//		}
//		
//		robot.keyPress(KeyEvent.VK_ENTER);
//		robot.delay(200);
//		robot.keyRelease(KeyEvent.VK_ENTER);
//		
//		WebElement carecoorinator = driver.findElement(By.cssSelector("#AppDetailsSec_1_Item_2"));
//		if (carecoorinator.isDisplayed() && carecoorinator.isEnabled()) {
//			carecoorinator.click();
//		} else {
//		    System.out.println("Element is not interactable");
//		}
//		
//		Thread.sleep(30000);
//		js.executeScript("arguments[0].click();", driver.findElement(By.xpath("//*[@data-appid='mzk_MazikCareCareCoordination_published']")));
//		js.executeScript("arguments[0].scrollIntoView();", driver.findElement(By.xpath("//*[text()=\"Patients\"]")));
//		js.executeScript("arguments[0].click();", driver.findElement(By.xpath("//*[text()=\"Patients\"]")));

		

	}

}
