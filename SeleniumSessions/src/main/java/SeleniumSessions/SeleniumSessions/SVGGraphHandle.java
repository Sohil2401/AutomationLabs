package SeleniumSessions.SeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SVGGraphHandle {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://petdiseasealerts.org/forecast-map#/");
		driver.manage().window().maximize();
		Thread.sleep(6000);

		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[contains(@id,'map-instance')]")));

		String svgxpath = "//*[local-name()='svg' and @id='map-svg']//*[name()='g' and @id='regions']//*[name()='path']";

		List<WebElement> statesList = driver.findElements(By.xpath(svgxpath));

		System.out.println(statesList.size());// 51

		Actions act = new Actions(driver);
		//act.pause(200).sendKeys(Keys.PAGE_DOWN).pause(200).sendKeys(Keys.PAGE_UP).perform();

		for (WebElement e : statesList) {
			try {
			act.moveToElement(e).pause(200).perform();}
			catch(Exception e1) {
				act.scrollByAmount(0, 200);
				act.moveToElement(e).pause(200).perform();
			}
			String stateName = e.getAttribute("name");
			System.out.println(stateName);
			if (stateName.contains("Maryland")) {
				e.click();
				break;
			}
		}
		
		String countyXpath = "(//*[name()='g' and @class='subregion' ])[21]//*[name()='path']";
		List<WebElement> marylandCounty = driver.findElements(By.xpath(countyXpath));
		act.pause(200).sendKeys(Keys.PAGE_DOWN).pause(200).sendKeys(Keys.PAGE_UP).perform();
		for(WebElement e:marylandCounty) {
			try {
			act.moveToElement(e).pause(200).perform();}
			catch(Exception e1) {
				act.scrollByAmount(0, 100);
				act.moveToElement(e).pause(200).perform();
			}
			String countyName = e.getAttribute("name");
			System.out.println(countyName);
		}
		

	}

}
