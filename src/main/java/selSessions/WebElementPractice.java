package selSessions;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementPractice {

	static WebDriver driver;
	
	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
			
		//create a webelement(FindElement) & perform action (click, sendkeys, capture text,isdisplayed)
		
		//1st approach
//		driver.findElement(By.id("input-email")).sendKeys("tom@gmail.com");
//	    driver.findElement(By.id("input-password")).sendKeys("input123");
	    
	    //2nd approach
	    
//	    WebElement emaliEle = driver.findElement(By.id("input-email"));
//	    WebElement passWord = driver.findElement(By.id("input-password"));
//		
//	    emaliEle.sendKeys("tom1@gmail.com");
//	    passWord.sendKeys("password123");
	    
	    //3rd approach
//	    By email = By.id("input-email");
//	    By pswd = By.id("input-password");
//		
//		WebElement emailEle = driver.findElement(email);
//	    WebElement passEle =  driver.findElement(pswd);
//		
//	    emailEle.sendKeys("tom@gmail.com");
//	    passEle.sendKeys("password123");
		
		//4th By Locator + generic util(method)
        
//		 By email = By.id("input-email");
//       By pswd = By.id("input-password");
//	
//       getEle(email).sendKeys("tom@gmail.com");
//       getEle(pswd).sendKeys("paswword@123");
//	
		//5th By Locator + generic util(method)+generic sendkeys method
		
//	     By email = By.id("input-email");
//         By pswd = By.id("input-password");         
//         doSendKeys(email,"input-email");
//         doSendKeys(pswd ,"input-password");		
		
		//6th By Locator + generic util(method)+generic sendkeys method
		
		
		
		
		
//	}
//	
//	public static void doSendKeys(By locator, String value) {
//		getEle(locator).sendKeys(value);
//	}
//	
//	public static WebElement getEle(By locator)
//	{	return driver.findElement(locator);
//	}
	
}
}
