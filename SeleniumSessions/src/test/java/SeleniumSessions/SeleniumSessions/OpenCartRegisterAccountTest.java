package SeleniumSessions.SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Util.BrowserUtil;
import Util.ElementUtil;

public class OpenCartRegisterAccountTest {

	public static void main(String[] args) {
		String url = "https://naveenautomationlabs.com/opencart/index.php?route=account/register";
		By firstName = By.id("input-firstname");
		By lastName = By.id("input-lastname");
		By eMail = By.id("input-email");
		By teliphone = By.id("input-telephone");
		By password = By.id("input-password");
		By confirmPass = By.id("input-confirm");
		
		
		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.initializeDeiver("Chrome");
		br.launchURL(url);
		
		
		ElementUtil elUtil = new ElementUtil(driver);
		elUtil.doSendKeys(firstName, "Sohil");
		elUtil.doSendKeys(lastName, "Cherkulwar");
		elUtil.doSendKeys(eMail, "sohilcherkulwar01@gmail.com");
		elUtil.doSendKeys(teliphone, "9970722401");
		elUtil.doSendKeys(password, "Soh@123");
		elUtil.doSendKeys(confirmPass, "Soh@123");
		

	}

}
