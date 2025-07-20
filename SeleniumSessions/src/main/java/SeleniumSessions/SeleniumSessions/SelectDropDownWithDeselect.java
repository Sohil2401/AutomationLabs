package SeleniumSessions.SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDownWithDeselect {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.get("https://html.com/attributes/select-multiple/");

		By multiSelectDropDown = By.xpath("//select[@multiple]");

		Select select = new Select(driver.findElement(multiSelectDropDown));

		boolean isMultiple = select.isMultiple();

		System.out.println(isMultiple);

		if (isMultiple) {
			select.selectByVisibleText("American flamingo");
			select.selectByVisibleText("Greater flamingo");
			select.selectByVisibleText("Lesser flamingo");
		}
		Thread.sleep(2000);
		// select.deselectAll();

		select.deselectByVisibleText("Greater flamingo");

		Thread.sleep(2000);

		select.deselectAll();

	}

}
