package SeleniumSessions.SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsClickSendKeys {
	
	static WebDriver driver;

	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		By email = By.id("input-email");
		By password = By.id("input-password");
		By loginBtn = By.xpath("//input[@type='submit']");
		
		Actions act = new Actions(driver);
		
//		act.sendKeys(getElement(email), "naveen@gmail.com").perform();
//		act.sendKeys(getElement(password),"Naveen@123").perform();
//		act.click(getElement(loginBtn)).perform();
		
		doActionsSendKeys(email, "Sohil@gmail.com");
		doActionsSendKeys(password, "2401");
		doActionsClick(loginBtn);
		

	}
	
	public static WebElement getElement(By locato){
		return driver.findElement(locato);
	}
	
	public static void doActionsSendKeys(By locator, String value) {
		Actions act = new Actions(driver);
		act.moveToElement(getElement(locator)).click().sendKeys(value).build().perform();
	}
	
	public static void doActionsClick(By locator) {
		Actions act = new Actions(driver);
		act.moveToElement(getElement(locator)).click().perform();
	}

}
