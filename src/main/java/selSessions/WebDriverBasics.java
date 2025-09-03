package selSessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverBasics {

	public static void main(String[] args) {
		
		//open broswer: chrome
		
		WebDriver driver = new ChromeDriver();
		
		//enter the url
		
		driver.get("http://www.google.com");
		
		//get the page title
		
		String pagetitle = driver.getTitle();
		System.out.println("The pagetitle is " + pagetitle);
		
		//validation point actual vs exp result
		if(pagetitle.equals("Google")) {
			
			System.out.println("The test is pass" + pagetitle );
		}
		else
		{
			System.out.println("The test is fail");
		}
	
	    driver.quit();
	
	}  
	
	

}
