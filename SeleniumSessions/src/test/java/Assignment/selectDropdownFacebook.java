package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Util.ElementUtil;

public class selectDropdownFacebook {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		
		By birthDay = By.id("day");
		By birthMonth = By.id("month");
		By birthYear = By.id("year");
		
		ElementUtil elUtil = new ElementUtil(driver);
		
		elUtil.doSelectByIndex(birthDay, 23);
		elUtil.doSelectByValue(birthMonth, "8");
		elUtil.doSelectByVisibleText(birthYear, "1998");
	}

}
