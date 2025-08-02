package SeleniumSessions.SeleniumSessions;

import java.sql.Time;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsSendKeysWithPause {
	static WebDriver driver;

	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		driver.manage().window().maximize();
		
		By firstName = By.id("input-firstname");
		By lastName = By.id("input-lastname");
		
		By email = By.id("input-email");
		By telephone = By.id("input-telephone");
		
		By password = By.id("input-password");
		By confirmPassword = By.id("input-confirm");
		By subscribeYes = By.linkText("Yes");
		By subscribeNo = By.linkText("No");
		By privacyPolicyCheckbox = By.xpath("//a[@class='agree']/following-sibling::input[@type='checkbox']");
		
		doSendKeysWithPause(firstName, "Sohil");
		doSendKeysWithPause(lastName, "Cherkulwar");
		doSendKeysWithPause(email, "sohilcherkulwar@hmail.com");
		doSendKeysWithPause(telephone, "9970722401");
		doSendKeysWithPause(password, "sohil@123");
		doSendKeysWithPause(confirmPassword, "sohil@123");
		//doActionsClick(subscribeYes);
		doActionsClick(privacyPolicyCheckbox);
		
	
	}
	
	public static void doSendKeysWithPause(By locator, String value) {
		Actions act = new Actions(driver);
		char charvalue[]= value.toCharArray();
		for(char ch : charvalue) {
			act.sendKeys(getElement(locator), String.valueOf(ch))
				.pause(200)
					.perform();
		}
	}
	
	public static void doSendKeysWithPause(By locator, String value,int pauseTime) {
		Actions act = new Actions(driver);
		char charvalue[]= value.toCharArray();
		for(char ch : charvalue) {
			act.sendKeys(getElement(locator), String.valueOf(ch))
				.pause(pauseTime)
					.perform();
		}
	}
	
	public static WebElement getElement(By locato){
		return driver.findElement(locato);
	}
	
	public static void doActionsClick(By locator) {
		Actions act = new Actions(driver);
		act.moveToElement(getElement(locator)).click().perform();
	}

}
