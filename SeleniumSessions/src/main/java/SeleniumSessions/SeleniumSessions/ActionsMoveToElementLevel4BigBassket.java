package SeleniumSessions.SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import Util.ElementUtil;

public class ActionsMoveToElementLevel4BigBassket {
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.get("https://www.bigbasket.com/");

		By shopByCategory = By.xpath("(//span[text()='Shop by'])[2]");
		
		By electronics = By.xpath("//a[text()='Electronics']");

		By fashion = By.xpath("(//a[text()='Fashion'])[2]");
		
		By mensApparel = By.linkText("Men's Apparel");
		
		By ethnicWearforMen = By.linkText("Ethnic Wear for Men");
		
		By beverages = By.linkText("Beverages");
		
		By tea = By.linkText("Tea");
		
		By greenTea = By.linkText("Green Tea");
		
		
//		getElement(shopByCategory).click();
//		Thread.sleep(2000);
//		actions.moveToElement(getElement(beverages)).perform();
//		Thread.sleep(2000);
//		actions.moveToElement(getElement(tea)).perform();
//		Thread.sleep(2000);
//		getElement(greenTea).click();
		
		//menuSubmenuHandlingLevel4(shopByCategory, beverages, tea, greenTea);
		
		//menuSubmenuHandlingLevel4(shopByCategory , fashion, mensApparel, ethnicWearforMen);
		
		ElementUtil eleUtil = new ElementUtil(driver);
		eleUtil.menuSubMenuHandlingLevel4(shopByCategory, beverages, tea, greenTea, "Click");

	}

	
}
