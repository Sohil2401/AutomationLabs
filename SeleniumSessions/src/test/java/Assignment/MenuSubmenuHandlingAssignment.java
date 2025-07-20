package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MenuSubmenuHandlingAssignment {
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
	
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		By menuDesktops = By.xpath("//a[text()='Desktops']");
		
		By menuLaptopsAndNotebooks = By.xpath("//a[text()='Laptops & Notebooks']");
		
		By menuComponents = By.xpath("//a[text()='Components']");
		
		By submenuPC0 = By.xpath("//a[text()='PC (0)']");
		
		//Macs
		
		By submenuMacs = By.xpath("//a[contains(text(),'Macs')]");
		
		menuSubmenuHandlingLevel2(menuDesktops, submenuPC0);
		driver.navigate().back();
		menuSubmenuHandlingLevel2(menuLaptopsAndNotebooks, submenuMacs);

	}
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}
	
	public static void menuSubmenuHandlingLevel2(By parentMenu, By childMenu) throws InterruptedException {
		Actions actions = new Actions(driver);
		actions.moveToElement(getElement(parentMenu)).build().perform();
		Thread.sleep(2000);
		getElement(childMenu).click();
	}


}
