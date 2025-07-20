package SeleniumSessions.SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import Util.ElementUtil;

public class ActionsDragAndDrop {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();

		driver.get("https://jqueryui.com/resources/demos/droppable/default.html");

		By sourceLocator = By.id("draggable");
		By  targetLocator = By.id("droppable");
		
		//dragAndDrop(sourceLocator, targetLocator);
		
		// Return Type of build() --> Action (Interface)
		// Return Type of perform() --> Void
		
		Actions act = new Actions(driver);
		//act.clickAndHold(getElement(sourceLocator)).moveToElement(getElement(targetLocator)).release().build().perform();
		
		act.dragAndDrop(getElement(sourceLocator), getElement(targetLocator)).perform();
		
		
		
	}
	
	public static void dragAndDrop(By sourceLocator, By targetLocator) {
		Actions act = new Actions(driver);
		act.clickAndHold(getElement(sourceLocator)).moveToElement(getElement(targetLocator)).release().build().perform();
	} 
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
}
	

}
