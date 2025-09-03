package selSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class CrickInfoScoreCardWebTable {
	
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
	
			driver = new EdgeDriver();
			driver.get("https://www.espncricinfo.com/series/india-in-england-2025-1445348/england-vs-india-2nd-test-1448350/full-scorecard");
			Thread.sleep(2000);

		
			String Wktname = getWicketKeepetName("Karun Nair");
			System.out.println(Wktname);
			
			Wktname = getWicketKeepetName("KL Rahul");
			System.out.println(Wktname);
	}

	public static String getWicketKeepetName(String batsman){
		
		String wktTakerName = driver.
			       findElement
			          (By.xpath("//span[text()='"+batsman+"']/ancestor::td/following-sibling::td//span/span"))
			              .getText();
	    return wktTakerName;
			    
	}
	
	
	
	
}
