package selSessions;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PseudoElementConcept {

	public static void main(String[] args) throws InterruptedException {
	
		
		//pseudo element used with pseudo classes
		//pseudo class
		// ::before ::after
		
		 WebDriver driver = new ChromeDriver();
		 driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		 Thread.sleep(3000);
		
		 String str = "return window.getComputedStyle(document.querySelector(\"label[for='input-firstname']\"), '::before').getPropertyValue('content')";
		 
		 JavascriptExecutor js = (JavascriptExecutor)driver;

         String content = js.executeScript(str).toString();

        System.out.println(content);
        
        if(content.contains("*"))
        	
        {
        	System.out.println("first name is mandatory");
        }
		
	}

}
