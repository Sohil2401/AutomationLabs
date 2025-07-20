package SeleniumSessions.SeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class BigBasketPrintDropdownOptionsAssignment {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.get("https://www.bigbasket.com/");
		By shopByCategory = By.xpath("(//span[text()='Shop by'])[2]");
		By electronics = By.linkText("Electronics");

		driver.manage().window().maximize();
		driver.findElement(By.xpath("(//span[contains(text(),'Shop by')])[2]")).click();
		Actions act = new Actions(driver);

		List<WebElement> level1= driver.findElements(By.xpath("((//div[contains(@id,'headlessui-menu-items')])[2]//ul)[1]//a"));
		
		
		for(WebElement lvl1 : level1) {
			act.moveToElement(lvl1).perform();
			Thread.sleep(500);
			System.out.println("****************************************************************************");
			System.out.println(lvl1.getText());
			System.out.println("****************************************************************************");
			List<WebElement> level2 = driver.findElements(By.xpath("((//div[contains(@id,'headlessui-menu-items')])[2]//ul)[2]//a"));
			for(WebElement lvl2 : level2) {
				act.moveToElement(lvl2).perform();
				Thread.sleep(500);
				System.out.println("-------------------------------------------------------------------------");
				System.out.println(lvl2.getText());
				System.out.println("-------------------------------------------------------------------------");
				List<WebElement> level3 = driver.findElements(By.xpath("(((//div[contains(@id,'headlessui-menu-items')])[2]//ul))[3]//a"));	
				for(WebElement lvl3 : level3) {
					act.moveToElement(lvl3).perform();
					Thread.sleep(500);
					System.out.println(lvl3.getText());
				}
			}
		}

	}

}
