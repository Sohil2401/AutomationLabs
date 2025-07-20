package SeleniumSessions.SeleniumSessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class SessionIDConcept {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		
		
		System.out.println(SessionIDConcept.getSessionID(driver));
		
		driver.get("https://www.google.com");
		
		System.out.println(SessionIDConcept.getSessionID(driver));
		
		String title = driver.getTitle();
		
		System.out.println(SessionIDConcept.getSessionID(driver));
		
		System.out.println("Page Title : "+title);
		
		System.out.println(SessionIDConcept.getSessionID(driver));
		
		String url = driver.getCurrentUrl();
		
		System.out.println(SessionIDConcept.getSessionID(driver));
		
		System.out.println("Page URL : "+url);
		
		System.out.println(SessionIDConcept.getSessionID(driver));
		
		driver.close();
		System.out.println("Browser Closed");
		System.out.println(SessionIDConcept.getSessionID(driver));
		
		
		driver = new ChromeDriver();
		
		System.out.println(SessionIDConcept.getSessionID(driver));
		
		driver.get("https://www.google.com");
		
		System.out.println(SessionIDConcept.getSessionID(driver));
		
		System.out.println(driver.getTitle());
		
		System.out.println(SessionIDConcept.getSessionID(driver));
		
		driver.quit();
		
		System.out.println(SessionIDConcept.getSessionID(driver));

	}
	
	public static String getSessionID(WebDriver driver)
	{
		try {
		String sessionId = ((RemoteWebDriver) driver).getSessionId().toString();
		return sessionId;
		}
		catch(Exception e)
		{
			return "NULL";
		}
	}

}
