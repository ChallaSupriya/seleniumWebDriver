package day14;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
		driver.manage().window().maximize();
		
		
		//Single file upload
	   /* driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys("D:\\Testing file formats\\Logic App pdf doc.pdf");
		if(driver.findElement(By.xpath("//ul[@id=\"fileList\"]//li")).getText().equals("Logic App pdf doc.pdf"))
		{
			System.out.println("File uploaded successfully");
		}
		else {
			System.out.println("Upload failed...");
		}
		*/
		
		//Multiple files upload
		String file1 = "D:\\Testing file formats\\Logic App pdf doc.pdf";
		String file2 = "D:\\Testing file formats\\Logic App image doc.jpg";
		
		driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys(file1+"\n"+file2 );
        
	}

}
