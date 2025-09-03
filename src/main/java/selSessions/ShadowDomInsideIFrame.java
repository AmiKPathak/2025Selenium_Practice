package selSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShadowDomInsideIFrame {

	public static void main(String[] args) throws InterruptedException {
		

		    WebDriver driver = new ChromeDriver();
		    driver.get("https://selectorshub.com/shadow-dom-in-iframe/");
		    Thread.sleep(3000);

	//browser --> page --> iframe ---> shadow dom --> element
		    
		    driver.switchTo().frame("pact");
		    
		    String str = "return document.querySelector(\"#snacktime\").shadowRoot.querySelector(\"#tea\")";
		    
		    JavascriptExecutor js = (JavascriptExecutor)driver;
		    
		    //DOM HTML to WebElement
		    
		    WebElement teaName = (WebElement)js.executeScript(str);
		    teaName.sendKeys("gingertea");
		    
		    driver.switchTo().defaultContent();
		    
		    
		    
		    
		    
		    
	
	}

}
