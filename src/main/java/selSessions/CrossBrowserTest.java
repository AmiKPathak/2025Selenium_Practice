package selSessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CrossBrowserTest {

	 static WebDriver driver ;
	
	public static void main(String[] args) {
	  
		String browser = "edge";
		
		switch (browser.toLowerCase().trim()) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			
		default:
			System.out.println("Plz pass correct browser" + browser);
			throw new BrowserException("===INVALID Browser====");
		
		}
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		String title = driver.getTitle();
		System.out.println("The page titile is:" + title);
		
		if(title.equals("Account Login")) 
		{
			System.out.println("The title is correct");
		}
		else {
			System.out.println("The title is incorrect");
		}
		
		String pageUrl = driver.getCurrentUrl();
		System.out.println("The page URL is " + pageUrl);
		
		if(pageUrl.contains("account/login"))

        {
	     System.out.println("The pageurl is correct");
	   
        }
		driver.quit();
		
		
		
		
	}

}
