package SeleniumSessions.SeleniumSessions;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateToMethods {

	public static void main(String[] args) throws InterruptedException, MalformedURLException {
		WebDriver driver = new ChromeDriver();
		//driver.get("https://www.google.com/");
		//Thread.sleep(1000);
		
		driver.navigate().to("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		System.out.println(driver.getTitle());
		Thread.sleep(1000);
		
		driver.navigate().to(new URL("https://www.google.com/"));
		
		System.out.println(driver.getTitle());

	}

}
