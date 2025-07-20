package Util;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserUtil {
	WebDriver driver;
	String url;

	public WebDriver initializeDeiver(String browserName) {
		switch (browserName.toLowerCase().trim()) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;

		case "fireFox":
			driver = new FirefoxDriver();
			break;
		default:
			throw new RuntimeException("====Invalid Browser====");
		}
		return driver;
	}

	public void launchURL(String url) {
		if (url == null) {
			throw new RuntimeException("====URL IS NULL====");
		} else if (url.indexOf("http") != 0) {
			throw new RuntimeException("====INVALID URL >>>> http is missing====");
		} else {
			driver.get(url);
		}
	}

	public String getPageTitle() {
		return driver.getTitle();
	}

	public String getPageURL() {
		return driver.getCurrentUrl();
	}

	public void closeBrowser() {
		driver.close();
	}

	public void quitBrowser() {
		driver.quit();
	}

}
