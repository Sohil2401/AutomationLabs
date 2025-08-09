package SeleniumSessions.SeleniumSessions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ExplicitWaitConcept {
	
	static WebDriver driver;

	public static void main(String[] args) {
		
		// WebDriverWait(C) --> Extends --> FluintWait(C) --Impliments--> Wait(I) --> until();
		
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		By email = By.id("input-email");
		By password = By.id("input-password");
		By loginBtn = By.xpath("//input[@value='Login']");
		

	}
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}
	
	

}
