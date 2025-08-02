package Util;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class ElementUtil {

	private WebDriver driver;
	private Actions act;

	public ElementUtil(WebDriver driver) {
		this.driver = driver;
		act = new Actions(driver);
	}

	public WebElement getElement(By locator) {
			return driver.findElement(locator);
	}

	public void doSendKeys(By locator, String value) {

		getElement(locator).sendKeys(value);
	}
	
	public void doClick(By locator) {
		getElement(locator).click();
	}
	
	public String getText(By locator) {
		return getElement(locator).getText();
	}
	
	public boolean isElementDisplayed(By locator) {
		try {
			return getElement(locator).isDisplayed();
		}
		catch (NoSuchElementException e) {
			System.out.println("Element is not displayed on the page :"+locator);
			return false;
		}
		
	}
	
	public List<WebElement> getElements(By locator) {
		return driver.findElements(locator);
	}
	
	public int getElementsCount(By locator) {
		return driver.findElements(locator).size();
	}
	
	public List<String> getElementsTextList(By locator) {
		List<WebElement> elements = getElements(locator);
		List<String> elementsTextList = new ArrayList<String>();
		for (WebElement element : elements) {
			if (element.getText().length() != 0) {
				elementsTextList.add(element.getText());
			}
		}
		return elementsTextList;
	}
	
	// ***************  Select Based Drop Down *****************
	
	
	public void doSelectByIndex(By locator, int index) {
		Select select = new Select(getElement(locator));
		select.selectByIndex(index);
	}
	
	public void doSelectByVisibleText(By locator, String text) {
		Select select = new Select(getElement(locator));
		select.selectByVisibleText(text);
	}
	
	public void doSelectByValue(By locator, String value) {
		Select select = new Select(getElement(locator));
		select.selectByValue(value);
	}
	
	public int getDropDownOptionCount(By locator) {
		Select select = new Select(getElement(locator));
		return select.getOptions().size();
	}

	public List<String> getDropdownValuesList(By locator) {
		Select select = new Select(getElement(locator));
		List<WebElement> elements = select.getOptions();
		List<String> s = new ArrayList<String>();
		for (WebElement e : elements) {
			s.add(e.getText());
		}
		return s;
	}
	
	public String getDropdownFirstSelectedValue(By locator) {
		Select select = new Select(getElement(locator));
		return select.getFirstSelectedOption().getText();
	}
	
	
	//***************** Actions Util *********************
	
	public void moveToElement(By locator) {
		act.moveToElement(getElement(locator)).perform();
	}
	
	public void menuSubmenuHandlingLevel2(By parentMenu, By childMenu) throws InterruptedException {
		moveToElement(parentMenu);
		Thread.sleep(2000);
		doClick(childMenu);
	}
	
	public void menuSubMenuHandlingLevel3(By menuLevel1, By menuLevel2, By menuLevel3) throws InterruptedException {
		doClick(menuLevel1);
		Thread.sleep(1000);
		moveToElement(menuLevel2);
		Thread.sleep(1000);
		doClick(menuLevel3);
	}

	public void menuSubMenuHandlingLevel4(By menuLevel1, By menuLevel2, By menuLevel3, By menuLevel4, String actionType)
			throws InterruptedException {
		if (actionType.equalsIgnoreCase("click")) {
			doClick(menuLevel1);
		} else if (actionType.equalsIgnoreCase("mousehover")) {
			moveToElement(menuLevel1);
		}
		Thread.sleep(1000);
		moveToElement(menuLevel2);
		Thread.sleep(1000);
		moveToElement(menuLevel3);
		Thread.sleep(1000);
		doClick(menuLevel4);
	}
	
	public void dragAndDrop(By sourceLocator, By targetLocator) {
		Actions act = new Actions(driver);
		act.clickAndHold(getElement(sourceLocator)).moveToElement(getElement(targetLocator)).release().build().perform();
	} 
	
	public void doActionsSendKeys(By locator, String value) {
		act.moveToElement(getElement(locator)).click().sendKeys(value).build().perform();
	}
	
	public void doActionsClick(By locator) {
		act.moveToElement(getElement(locator)).click().perform();
	}
	
	public void doSendKeysWithPause(By locator, String value) {
		char charvalue[]= value.toCharArray();
		for(char ch : charvalue) {
			act.sendKeys(getElement(locator), String.valueOf(ch))
				.pause(200)
					.perform();
		}
	}
	
	public void doSendKeysWithPause(By locator, String value,int pauseTime) {
		char charvalue[]= value.toCharArray();
		for(char ch : charvalue) {
			act.sendKeys(getElement(locator), String.valueOf(ch))
				.pause(pauseTime)
					.perform();
		}
	}
	
	



}
