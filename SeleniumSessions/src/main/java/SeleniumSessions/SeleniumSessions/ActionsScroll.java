package SeleniumSessions.SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsScroll {
	
	static WebDriver driver;

	public static void main(String[] args) {
		// Scrolling Using Actions Class
		
		driver = new ChromeDriver();
		//driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		driver.get("https://www.amazon.co.in");
		driver.manage().window().maximize();
		Actions act = new Actions(driver);
		By element = By.xpath("//a[@aria-label='Amazon India Home']");
		By element2 = By.xpath("//a[contains(@aria-label,'Choose a country/region for shopping.')]");
		
		//1. Partial Scroll
		act.pause(200).sendKeys(Keys.PAGE_DOWN).pause(200).sendKeys(Keys.PAGE_UP).perform();
		
		//2. Go to the footer of the page 
		act.pause(500).sendKeys(Keys.CONTROL).sendKeys(Keys.END).perform();
		
		act.pause(500).sendKeys(Keys.CONTROL).sendKeys(Keys.HOME).perform();
		
		
		
		//3. Scroll to specific element  4.X
		
		act.pause(2000).scrollToElement(driver.findElement(element)).pause(2000).click(driver.findElement(element2)).perform();   
		

	}

}
