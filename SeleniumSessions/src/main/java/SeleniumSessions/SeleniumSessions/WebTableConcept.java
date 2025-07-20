package SeleniumSessions.SeleniumSessions;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class WebTableConcept {
	
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		
		driver = new ChromeDriver();
		driver.get("https://selectorshub.com/xpath-practice-page/");
		Thread.sleep(1000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		WebElement targetElement = driver.findElement(By.xpath("//a[text()='Joe.Root']/parent::td/preceding-sibling::td/input[@type='checkbox']"));
		//js.executeScript("arguments[0].scrollIntoView(true);", targetElement);
		js.executeScript("window.scrollTo(arguments[0], arguments[1]);", 0, 1000);
		Thread.sleep(3000);
		selectUser("Joe.Root");
		selectUser("Jordan.Mathews");
		List<String> userInfo = getUserInfoList("Joe.Root");
		for(String s:userInfo) {
			System.out.println(s);
		}
		
		System.out.println("-----------------------------------------------------");
		
		LinkedHashMap<String, String> userInfoMap = getUserInfoListMap("Joe.Root");
		for(String header:userInfoMap.keySet()) {
			System.out.println(header +" - "+userInfoMap.get(header));
		}

	}
	
	public static void selectUser(String username) {
		driver.findElement(By.xpath("//a[text()='"+username+"']/parent::td/preceding-sibling::td/input[@type='checkbox']")).click();
	}
	
	public static List<String> getUserInfoList(String username) {
		List<WebElement> userDetails = driver.findElements(By.xpath("//a[text()='"+username+"']/parent::td/following-sibling::td[@class='left']"));
		//List<WebElement> header = driver.findElements(By.xpath("//a[text()='Username']/parent::th/following-sibling::th"));
		List<String> userInfoList = new ArrayList<String>();
		//LinkedHashMap<String, String> userInfoList1= new LinkedHashMap<String, String>();
		for(WebElement e : userDetails) {
			userInfoList.add(e.getText());
		}
		return userInfoList;
	}
	
	public static LinkedHashMap<String, String> getUserInfoListMap(String username) {
		List<WebElement> userDetails = driver.findElements(By.xpath("//a[text()='"+username+"']/parent::td/following-sibling::td[@class='left']"));
		List<WebElement> header = driver.findElements(By.xpath("//a[text()='Username']/parent::th/following-sibling::th"));
		LinkedHashMap<String, String> userInfoList= new LinkedHashMap<String, String>();
		//System.out.println(userDetails.size());
		for(int i=0;i<userDetails.size();i++) {
			userInfoList.put(header.get(i).getText(), userDetails.get(i).getText());
		}
		return userInfoList;
	}

}
