package SeleniumSessions.SeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Util.BrowserUtil;
import Util.ElementUtil;

public class FetchRightPannelLinks {
	
	static WebDriver driver;

	public static void main(String[] args) {
		
		BrowserUtil browser = new BrowserUtil();
		
		driver = browser.initializeDeiver("Chrome");
		ElementUtil element = new ElementUtil(driver);
		browser.launchURL("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		By rigthtSidePannel = By.className("list-group-item");
		element.getElements(rigthtSidePannel);
		int elementCount = element.getElementsCount(rigthtSidePannel);
		System.out.println("Number of Element on the right side pannel = "+elementCount);
		List<String> rightPannelElementList =element.getElementsTextList(rigthtSidePannel);
		for(String elementText:rightPannelElementList) {
			System.out.println(elementText);
		}
		

	}

}
