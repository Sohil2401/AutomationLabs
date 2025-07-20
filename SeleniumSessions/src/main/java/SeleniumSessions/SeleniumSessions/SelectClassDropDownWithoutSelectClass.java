package SeleniumSessions.SeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SelectClassDropDownWithoutSelectClass {
	
	static WebDriver driver;

	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/contact-sales");
		
		By country = By.id("Form_getForm_Country");
		By employee = By.id("Form_getForm_NoOfEmployees");
		
		By countryOpt = By.xpath("//select[@id='Form_getForm_Country']/option");
		
//		List<WebElement> CountryElList =driver.findElements(countryOpt);
//		
//		for(WebElement e : CountryElList) {
//			if(e.getText().equals("India")) {
//				e.click();
//				break;
//			}
//		}
		
		selectSelectDropdownValue(countryOpt, "India");

	}
	
	public static void selectSelectDropdownValue(By locator,String value) {
		
		List<WebElement> list = getElements(locator);
		for(WebElement e : list) {
			if(e.getText().equals("India")) {
				e.click();
				break;
			}
		}
		
	}
	
	public static List<WebElement> getElements(By locator) {
		return driver.findElements(locator);
	}

}
