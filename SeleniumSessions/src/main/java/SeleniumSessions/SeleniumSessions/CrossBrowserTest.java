package SeleniumSessions.SeleniumSessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CrossBrowserTest {

	static WebDriver driver;

	public static void main(String[] args) {

		String browser = "Chrome";

		switch (browser.toLowerCase().trim()) {
		case "chrome":
			driver = new ChromeDriver();
			break;

		case "edge":
			driver = new ChromeDriver();
			break;

		default:
			System.out.println("Please Pass a correct browser..." + browser);
			break;
		}

		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

		String title = driver.getTitle();
		System.out.println(title);
		driver.quit();
		

	}

}
