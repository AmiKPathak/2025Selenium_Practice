package selSessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserUtil {

	WebDriver driver;
	
	 public WebDriver initDriver(String BrowserName)
	{
		
		System.out.println("Give browser name : " + BrowserName);
		
		switch (BrowserName.toLowerCase().trim())
		{
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
		default:
			System.out.println("Plz pass correct browser" + BrowserName);
			throw new BrowserException("===INVALID Browser====");
		}	
	    return driver;
    }
	
	 public void launchUrl(String url)
	 {
		 System.out.println("give me url: " + url);
		 if (url ==null)
		 {
			 throw new BrowserException("===INVALID Browser====url cannot be null");
		 }
		 if(url.indexOf("http") !=0)
		 {
			 throw new BrowserException("===INVALID Browser==== http should be at start");
		 }
		 driver.get(url);		 
	 }
	
	 public String PageTitle()
	 {
		 return driver.getTitle();
	
	 }
	 
	 public String getPageUrl()
	 {
		return driver.getCurrentUrl();
	 }
	 
	 public void closeBrowser()
	 {
		  driver.close();
	 }
	 
	 public void quitBrowser()
	 {
		 driver.quit();
	 }
	 
	 
}


	

