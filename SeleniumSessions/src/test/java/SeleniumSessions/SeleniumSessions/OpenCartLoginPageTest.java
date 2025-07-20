package SeleniumSessions.SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Util.BrowserUtil;
import Util.ElementUtil;

public class OpenCartLoginPageTest {

	public static void main(String[] args) {
		BrowserUtil brUtil = new BrowserUtil();
		WebDriver driver = brUtil.initializeDeiver("chrome");
		brUtil.launchURL("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		ElementUtil elmUtil = new ElementUtil(driver);
		By emailId = By.id("input-email");
		By pass = By.id("input-password");
		elmUtil.doSendKeys(emailId, "tom@gmail.com");
		elmUtil.doSendKeys(pass, "tom@123");
		//brUtil.quitBrowser();

	}

}
