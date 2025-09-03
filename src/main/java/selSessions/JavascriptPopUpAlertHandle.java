package selSessions;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class JavascriptPopUpAlertHandle {


		
		static WebDriver driver;
		
		public static void main(String[] args) throws InterruptedException {
			
			driver = new EdgeDriver();
			driver.get("https://the-internet.herokuapp.com/javascript_alerts");
			Thread.sleep(4000);
		
			driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
			Thread.sleep(2000);
			Alert alert = driver.switchTo().alert();
			String text = alert.getText();
			System.out.println(text);
			
		

	}

}
