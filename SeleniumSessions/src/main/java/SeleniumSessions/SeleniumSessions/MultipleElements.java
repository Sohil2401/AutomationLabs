package SeleniumSessions.SeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleElements {
	
	static WebDriver driver;

	public static void main(String[] args) {
		driver = new ChromeDriver();
		//driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		driver.get("https://www.amazon.in/");
		List<WebElement> links =driver.findElements(By.tagName("a"));
		int size1 = links.size();
		System.out.println("Total Number of links : "+size1);
		
		for(int i = 0;i<size1; ++i) {
			String text = links.get(i).getText();
			if(text.length()!=0)
			System.out.println("Text of "+i+" Element = "+text);
		}
		
		System.out.println("-------------------------------------");
		
		for(WebElement e :links) {
			if(e.getText().length()!=0)
				System.out.println(e.getText());
		}
		
//		driver.get("https://www.amazon.in/");
//		List<WebElement> linksList =driver.findElements(By.tagName("a"));
//		System.out.println(linksList.size());
		
		
		// Total Number of Images 
		
		List<WebElement> imageList = driver.findElements(By.tagName("img"));
		
		System.out.println("Total Number of images on the page = "+imageList.size());

	}

}
