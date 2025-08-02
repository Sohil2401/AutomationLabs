package SeleniumSessions.SeleniumSessions;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class MultipleBrowserHandel {
	static WebDriver driver;

	public static void main(String[] args) {
		driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/contact-sales");
		driver.manage().window().maximize();
		
		By link = By.linkText("OrangeHRM");
		By facebookLink = By.xpath("//img[@alt='facebook logo']");
		By linkedInLink = By.xpath("//img[@alt='linkedin logo']");
		By youtubeLink = By.xpath("//img[@alt='youtube logo']");
		Actions act = new Actions(driver);
		act.pause(2000).scrollToElement(getElement(facebookLink)).perform();
		getElement(facebookLink).click();
		getElement(linkedInLink).click();
		getElement(youtubeLink).click();
		act.pause(4000).perform();
		Set<String> handels = driver.getWindowHandles();
		
		Iterator<String> it = handels.iterator();
		
		HashMap<String, String> hm = new HashMap<String, String>();
//		hm.put("MainHandel", null);
//		hm.put("FacebookHandel", null);
//		hm.put("LinkedInHandel", null);
//		hm.put("YoutubeHandel", null);
		while(it.hasNext()) {
			String handel =it.next();
			driver.switchTo().window(handel);
			System.out.println(driver.getCurrentUrl());
			if(driver.getCurrentUrl().contains("facebook")) {
				hm.put("facebook",handel);
				System.out.println("facebook handel : "+hm.get("facebook"));
			}
			else
				if(driver.getCurrentUrl().contains("linkedin")) {
					hm.put("linkedin",handel);
					System.out.println("linkedin handel : "+hm.get("linkedin"));
				}
				else
					if(driver.getCurrentUrl().contains("youtube")) {
						hm.put("youtube",handel);
						System.out.println("youtube handel : "+hm.get("youtube"));
					}
					else {
						hm.put("Parent", handel);
						System.out.println("parent handel : "+handel);
					}
		}
		act.pause(4000).perform();
		driver.switchTo().window(hm.get("youtube"));
		
		//*******************  Youtube Locators
		By videos = By.xpath("//div[text()='Videos']");
		By video = By.xpath("//a[@id='thumbnail']//img");
		
		getElement(videos).click();
		act.pause(2000).perform();
		getElement(video).click();
		act.pause(2000).perform();
		driver.close();
		driver.switchTo().window(hm.get("facebook"));
		//*********** FaceBook Locators ****************
		By email = By.xpath("//input[@name='email' and @tabindex]");
		By password = By.xpath("//span[text()='Password']/following-sibling::input");
	    
		getElement(email).sendKeys("sohil@gmailcom");
		getElement(password).sendKeys("Sohil");
		act.pause(2000).perform();
		driver.close();

	}
	
	public static WebElement getElement(By locato){
		return driver.findElement(locato);
	}

}
