package SeleniumSessions.SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploadPopUp {
	
	static WebDriver driver;

	public static void main(String[] args) {
		driver = new ChromeDriver();
		driver.get("https://practice.expandtesting.com/upload");
		driver.manage().window().maximize(); 
		//Tag type=file should be there 
		driver.findElement(By.id("fileInput")).sendKeys("C:\\Sohil\\Sohil Ravi Resume.pdf");

	}

}
