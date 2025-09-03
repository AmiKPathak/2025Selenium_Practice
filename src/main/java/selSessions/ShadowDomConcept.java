package selSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;

public class ShadowDomConcept {

	public static void main(String[] args) throws InterruptedException {

    WebDriver driver = new ChromeDriver();
    driver.get("https://selectorshub.com/iframe-in-shadow-dom/");
    Thread.sleep(3000);
    
    //driver.findElement(By.id("pizza")).sendKeys("veg pizza");
     String script = "return document.querySelector(\"#userName\").shadowRoot.querySelector(\"#app2\").shadowRoot.querySelector(\"#pizza\")";
    	
     JavascriptExecutor js = (JavascriptExecutor)driver;
     
     //DOM HTML element --->WebElement
     WebElement pizzaname = (WebElement)js.executeScript(script);
     pizzaname.sendKeys("veg Pizza");
	
	}

}
