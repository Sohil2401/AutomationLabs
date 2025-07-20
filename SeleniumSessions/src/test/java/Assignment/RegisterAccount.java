package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Util.BrowserUtil;
import Util.ElementUtil;

public class RegisterAccount {

	public static void main(String[] args) {
		By firstName = By.id("input-firstname");
		By lastName = By.name("lastname");
		By email = By.xpath("//*[@id=\"input-email\"]");
		By telephone = By.cssSelector("#input-telephone");
		By password= By.id("input-password");
		By passwordConfirm = By.id("input-confirm");
		By aggree = By.xpath("//*[@id=\"content\"]/form/div/div/input[1]");
		By continueBtn = By.cssSelector("#content > form > div > div > input.btn.btn-primary"); 
		By header = By.tagName("h1");
		
		
		BrowserUtil brutil = new BrowserUtil();
		WebDriver driver = brutil.initializeDeiver("chrome");
		brutil.launchURL("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		ElementUtil elutil = new ElementUtil(driver);
		elutil.doSendKeys(firstName, "Sohil");
		elutil.doSendKeys(lastName, "Cherkulwar");
		elutil.doSendKeys(email, "sohilcherkulwar02@gmail.com");
		elutil.doSendKeys(telephone, "9970722401");
		elutil.doSendKeys(password, "Aishusoh@2401!");
		elutil.doSendKeys(passwordConfirm, "Aishusoh@2401!");
		elutil.doClick(aggree);
		elutil.doClick(continueBtn);
		String headerText = elutil.getText(header);
		System.out.println(headerText);
		
		
		

	}

}
