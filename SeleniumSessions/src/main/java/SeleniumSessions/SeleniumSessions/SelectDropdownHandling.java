package SeleniumSessions.SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropdownHandling {

	// html tag is <select/>
	// Class : Select class in selenium to handle select tag drop down
	// select(Parent Tag) --> options (Child Tag)
	// If Select HTML tag is not present then we cannot use Select Class

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/contact-sales");

		By country = By.id("Form_getForm_Country");
		By employee = By.id("Form_getForm_NoOfEmployees");

//		WebElement countryEle = driver.findElement(country);
//		WebElement employeeEle = driver.findElement(employee);
//		Select select_country = new Select(countryEle);
//		Select select_emp = new Select(employeeEle);
//		select_country.selectByIndex(33); // Index --> Position number
//		Thread.sleep(2000);
//		select_country.selectByVisibleText("Australia"); // Check the text of the option
//		Thread.sleep(2000);
//		select_country.selectByValue("India"); // Check the value attribute
//		select_emp.selectByIndex(2);
		
		doSelectByIndex(country, 5);
		Thread.sleep(2000);
		doSelectByVisibleText(country, "Australia");
		Thread.sleep(2000);
		doSelectByValue(country, "India");
		Thread.sleep(2000);
		doSelectByIndex(employee, 2);

	}
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}
	
	public static void doSelectByIndex(By locator, int index) {
		Select select = new Select(getElement(locator));
		select.selectByIndex(index);
	}
	
	public static void doSelectByVisibleText(By locator, String text) {
		Select select = new Select(getElement(locator));
		select.selectByVisibleText(text);
	}
	
	public static void doSelectByValue(By locator, String value) {
		Select select = new Select(getElement(locator));
		select.selectByValue(value);
	}

}
