package SeleniumSessions.SeleniumSessions;

import Util.BrowserUtil;
import Util.VerificationUtil;

public class LoginPageTest {

	public static void main(String[] args){
		BrowserUtil brUtil = new BrowserUtil();
		
		brUtil.initializeDeiver("EDGE");
		brUtil.launchURL("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		String pageTitle = brUtil.getPageTitle();
		System.out.println(pageTitle);
		VerificationUtil.verifyEquals(pageTitle, "Account Login");
		String pageURL = brUtil.getPageURL();
		VerificationUtil.verifyContains(pageURL, "route=account/login");
		brUtil.quitBrowser();
		

	}

}
