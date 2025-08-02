package SeleniumSessions.SeleniumSessions;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptPopUpAlertHandl {
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		
		driver = new ChromeDriver();
		driver.get("http://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize(); 
		
		//By alert = By.linkText("Click for JS Alert");
		////button[text()='Click for JS Alert']
		By alert = By.xpath("//button[text()='Click for JS Alert']");
		By confirm = By.xpath("//button[text()='Click for JS Confirm']");
		By prompt = By.xpath("//button[text()='Click for JS Prompt']"); 
		By result = By.id("result");
		String resultText;
		getElement(alert).click();
		Alert alertobj = driver.switchTo().alert();
		String alertText = alertobj.getText();
		System.out.println(alertText);
		Thread.sleep(2000);
		alertobj.accept();
		resultText = getElement(result).getText();
		System.out.println(resultText);
		//alertobj.dismiss();
		
		getElement(confirm).click();
		alertobj = driver.switchTo().alert();
		String confirmText = alertobj.getText();
		System.out.println(confirmText);
		Thread.sleep(2000);
		//alertobj.accept();
		alertobj.dismiss();
		resultText = getElement(result).getText();
		System.out.println(resultText);
		
		getElement(prompt).click();
		alertobj = driver.switchTo().alert();
		String promptText = alertobj.getText();
		System.out.println(promptText);
		Thread.sleep(2000);
		alertobj.dismiss();
//		alertobj.sendKeys("I am learning");
//		Thread.sleep(2000);
//		alertobj.accept();
		resultText = getElement(result).getText();
		System.out.println(resultText);
		
		

	}
	
	public static WebElement getElement(By locato){
		return driver.findElement(locato);
	}

}
