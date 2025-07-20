package SeleniumSessions.SeleniumSessions;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropdownOptions {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/contact-sales");

		By country = By.id("Form_getForm_Country");
		By employee = By.id("Form_getForm_NoOfEmployees");

//		WebElement countryEle = driver.findElement(country);
//		WebElement employeeEle = driver.findElement(employee);

//		Select select_country = new Select(countryEle);
//
//		List<WebElement> allCountry = select_country.getOptions();
//
//		System.out.println("Total Number of Countries = " + allCountry.size());
//
//		for (WebElement e : allCountry) {
//			System.out.println(e.getText());
//		}

		List<String> countryList = getDropdownValuesList(country);

		System.out.println("Total Number of Countries = " + countryList.size());
		
		for (String s : countryList) {
			System.out.println(s);
		}
		
		List<String> employeeList = getDropdownValuesList(employee);
		System.out.println(employeeList);
		
		List<String> countryTestList = new ArrayList<String>();
		countryTestList.add("India");
		countryTestList.add("Austrelia");
		countryTestList.add("United Kingdom");
		System.out.println(countryList.containsAll(countryTestList));
		

	}
	
	public static int getDropDownOptionCount(By locator) {
		Select select = new Select(getElement(locator));
		return select.getOptions().size();
	}

	public static List<String> getDropdownValuesList(By locator) {
		Select select = new Select(getElement(locator));
		List<WebElement> elements = select.getOptions();
		List<String> s = new ArrayList<String>();
		for (WebElement e : elements) {
			s.add(e.getText());
		}
		return s;
	}

	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

}
