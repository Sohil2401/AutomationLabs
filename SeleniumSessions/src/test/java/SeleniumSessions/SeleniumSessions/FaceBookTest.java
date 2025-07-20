package SeleniumSessions.SeleniumSessions;

import Util.BrowserUtil;
import Util.VerificationUtil;

public class FaceBookTest{

	public static void main(String[] args) {
		
		BrowserUtil brUtil = new BrowserUtil();
		
		brUtil.initializeDeiver("edge");
		brUtil.launchURL("https://www.facebook.com/");
		String pageTitle = brUtil.getPageTitle();
		VerificationUtil.verifyEquals(pageTitle, "Facebook - log in or sign up");
		String pageURL = brUtil.getPageURL();
		VerificationUtil.verifyContains(pageURL,"facebook");
		brUtil.quitBrowser();
		
		

	}

}
