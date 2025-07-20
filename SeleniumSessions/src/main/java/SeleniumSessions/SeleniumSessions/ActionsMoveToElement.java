package SeleniumSessions.SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsMoveToElement {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.get("https://www.spicejet.com/");

		Actions actions = new Actions(driver);

		By addOns = By.xpath("//div[text()='Add-ons']");
		// 1.
		// actions.moveToElement(driver.findElement(addOns)).perform();
		// 2. build will combine all the actions and perform method will perform the
		// action
//		actions.moveToElement(getElement(addOns)).build().perform();

		By visaServices = By.xpath("//div[@class='css-76zvg2 r-homxoj r-ubezar' and text()='Visa Services']");

//		Thread.sleep(2000);
//		getElement(visaServices).click();
		
		By spiceClub = By.xpath("//div[text()='SpiceClub']");
		By instantVouchers = By.xpath("//div[text()='Instant Vouchers']");
		//menuSubmenuHandling(addOns, visaServices);
		menuSubmenuHandling(spiceClub, instantVouchers);

	}

	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}
	
	public static void menuSubmenuHandling(By parentMenu, By childMenu) throws InterruptedException {
		Actions actions = new Actions(driver);
		actions.moveToElement(getElement(parentMenu)).build().perform();
		Thread.sleep(2000);
		getElement(childMenu).click();
	}

}
