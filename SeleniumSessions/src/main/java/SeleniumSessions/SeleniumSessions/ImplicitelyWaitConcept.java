package SeleniumSessions.SeleniumSessions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitelyWaitConcept {
	
	static WebDriver driver;

	public static void main(String[] args) {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		By email = By.id("input-email");
		By password = By.id("input-password");
		By loginBtn = By.xpath("//input[@value='Login']");
		
		getElement(email).sendKeys("Sohil@gmail.com");
		getElement(password).sendKeys("sohil");
		getElement(loginBtn).click();
		
		//Home Page
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5)); // 5 seconds wait
		
		
		
		//product Page
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15)); // 15 sec wait
		
		
	}
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

}
