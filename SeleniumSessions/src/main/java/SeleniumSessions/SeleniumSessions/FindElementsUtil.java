package SeleniumSessions.SeleniumSessions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementsUtil {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();

		// driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

		driver.get("https://www.flipkart.com/");

		By links = By.tagName("a");
		By images = By.tagName("img");

		System.out.println("Number of Links : " + getElementsCount(links));
		System.out.println("Number of Images : " + getElementsCount(images));

		List<String> elementTextList = getElementsTextList(links);
		for (String elementText : elementTextList) {
			System.out.println(elementText);
		}
		
		if(elementTextList.contains("Login")) {
			System.out.println("Element List contains Login -- Pass");
			
		}
		
		List<String> expectedlist = Arrays.asList("Login", "Mobiles", "Flipkart Stories","Help Center");
		
		if(elementTextList.containsAll(expectedlist)) {
			System.out.println("Test pass ----- ");
		}
		else
			System.out.println("Test Fail");

	}

	public static List<WebElement> getElements(By locator) {
		return driver.findElements(locator);
	}

	public static int getElementsCount(By locator) {
		return driver.findElements(locator).size();
	}

	public static List<String> getElementsTextList(By locator) {
		List<WebElement> elements = getElements(locator);
		List<String> elementsTextList = new ArrayList<String>();
		for (WebElement element : elements) {
			if (element.getText().length() != 0) {
				elementsTextList.add(element.getText());
			}
		}
		return elementsTextList;
	}

}
