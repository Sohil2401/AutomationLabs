package SeleniumSessions.SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import Util.BrowserUtil;
import Util.ElementUtil;

public class WebElementConcept {

	public static void main(String[] args) {
//		WebDriver driver = new ChromeDriver();
//		
//		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		//2nd approach
//		
//		WebElement emailId =  driver.findElement(By.id("input-email"));
//		emailId.sendKeys("tom@gmail.com");
//		WebElement pass = driver.findElement(By.id("input-password"));
//		pass.sendKeys("tom@123");
		
		//3rd By locator
		
//		By emailId = By.id("input-email");
//		By pass = By.id("input-password");
//		
//		WebElement emailfield = driver.findElement(emailId);
//		WebElement passField = driver.findElement(pass);
//		emailfield.sendKeys("tom@gmail.com");
//		passField.sendKeys("tom@123");
		WebDriver driver;
		BrowserUtil brUtil = new BrowserUtil();
		driver = brUtil.initializeDeiver("chrome");
		brUtil.launchURL("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		ElementUtil elmUtil = new ElementUtil(driver);
		By emailId = By.id("input-email");
		By pass = By.id("input-password");
		elmUtil.doSendKeys(emailId, "tom@gmail.com");
		elmUtil.doSendKeys(pass, "tom@123");
		//brUtil.quitBrowser();
		
		
		
		
		

	}

}
