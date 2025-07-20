package SeleniumSessions.SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Util.BrowserUtil;
import Util.ElementUtil;

public class LocatorsConcept {

	public static void main(String args[]) {
		WebDriver driver;
		BrowserUtil brUtil = new BrowserUtil();
		driver = brUtil.initializeDeiver("chrome");
		ElementUtil elutil = new ElementUtil(driver);
		brUtil.launchURL("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		// 1. ID --> Unique Attribute

//		driver.findElement(By.id("input-email")).sendKeys("sohil@gmail.com");
//		driver.findElement(By.id("input-password")).sendKeys("sohil@gmail.com");

		// 2. Name attibute -- Can be duplicate
//		driver.findElement(By.name("email")).sendKeys("sohil@gmail.com");
//		driver.findElement(By.name("password")).sendKeys("sohil@gmail.com");

		// 3. Class Name : Attribute -- Can Be Duplicate --> Defines look and feel of
		// the element
		// Will use only if classname is unique
//		driver.findElement(By.className("form-control")).sendKeys("sohil@gmail.com");
//		driver.findElement(By.className("form-control")).sendKeys("sohil@123");
		// driver.findElement(By.className("img-responsive")).click();

//		By img= By.className("img-responsive");
//		
//		elutil.doClick(img);

		// 4. xpath --> Its is not an attributr its an address of the element in the dom

//			driver.findElement(By.xpath("//*[@id=\"input-email\"]")).sendKeys("sohil@gmail.com");
//			driver.findElement(By.xpath("//*[@id=\"input-password\"]")).sendKeys("Sohil@gmail.com");

		// 5. CCS Selector --> it is not an attribute

		driver.findElement(By.cssSelector("#input-email")).sendKeys("Sohil@gmail.com");
		driver.findElement(By.cssSelector("#input-password")).sendKeys("sohil@123");
		// #input-password
		
		
		//6 Linked Text --> Only for links 
		//Links htmlTag - <a>
		
		By forgotPass = By.linkText("Forgotten Password");
		
		//elutil.doClick(forgotPass);
		
		// 7. Partial Linked Text
		
		By forgotanPassword = By.partialLinkText("Forgotten");
		
		elutil.doClick(forgotanPassword);
		
		
		//8. TagName: HTML Tag 
		
		By pageHeader = By.tagName("h1");
		System.out.println(elutil.getText(pageHeader));
	}

}
