package SeleniumSessions.SeleniumSessions;

import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chromium.ChromiumDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class topCastingOptions {

	public static void main(String[] args) {

		// 1. ChromeDriver driver = new ChromeDriver();
		// Valid but not recomanded as it is limited to one browser only
		// Cannot be used for cross browser testing
		// ChromeDriver driver = new ChromeDriver();
		// FirefoxDriver driver1 = new FirefoxDriver();

		// 2. WebDriver driver = new ChromeDriver(); --> Highly recomanded
		// Valid and used for cross browser testing
		// WebDriver driver = new ChromeDriver();
		// driver = new FirefoxDriver();
		// driver = new EdgeDriver();

		// 3.
		// WebDriver driver = new RemoteWebDriver();
		// Valid and recomanded
		// Used for running the test on selenium grid, Remote, Server, AWS Cloud,

		// 4.
		// SearchContext driver = new ChromeDriver();
		// Valid but not recamanded

		// 5.
		// RemoteWebDriver driver =new ChromeDriver();
		// driver = new FirefoxDriver();
		// Valid and recomanded //Used for cross browser testing

		// 6
		// ChromiumDriver driver = new ChromeDriver();
		// Valid but not recamanded
		// Used only for Chrome and Edge Browsers
		// driver = new FirefoxDriver(); -> Not Allowed

	}

}
