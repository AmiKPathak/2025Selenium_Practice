package selSessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class sessionIDConcepts {
  //put in debug mode , you will notice same session id is maintained.
	public static void main(String[] args) {
	
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.google.com");
		
		String currentUrl = driver.getCurrentUrl();
		System.out.println("the currenturl is " + currentUrl);
		
        String title = driver.getTitle();
        System.out.println("The title is " + title);
        
        
   
     
	}

}
