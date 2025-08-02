package SeleniumSessions.SeleniumSessions;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class BrowserWindowHandle {
	
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/contact-sales");
		driver.manage().window().maximize();
		// New window is opened when we click on the ling and Element is having attribute target and value as _blank
		// --> target="_blank"
		By link = By.linkText("OrangeHRM");
		Actions act = new Actions(driver);
		act.pause(2000).scrollToElement(getElement(link)).perform();
		getElement(link).click();
		//1. Get Window Handels 
		Set<String> handels =  driver.getWindowHandles();
		Iterator<String> it = handels.iterator();
		String parentWindowId = it.next();
		String childWindowId = it.next();
		System.out.println("Parent Window ID = "+ parentWindowId);
		System.out.println("Child Window ID = "+ childWindowId);
		
		//2. Switching Work
		driver.switchTo().window(childWindowId);
		System.out.println("Child Window URL : "+driver.getCurrentUrl());
		//Close the window
		driver.close();
		//Come back to the parent window
		driver.switchTo().window(parentWindowId);
		System.out.println("Parent Window URL : "+driver.getCurrentUrl());
		
		By yourFirstName = By.id("Form_getForm_FullName");
		getElement(yourFirstName).sendKeys("Sohil");
		Thread.sleep(4000);
		
		driver.close();
	}
	
	public static WebElement getElement(By locato){
		return driver.findElement(locato);
	}

}
