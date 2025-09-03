package selAssignment;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ShadowDomAssignment {

	public static void main(String[] args) throws InterruptedException {
		
		    WebDriver driver = new ChromeDriver();
		    driver.get("https://books-pwakit.appspot.com/");
		    Thread.sleep(3000);
		    
		    //browser --> page --> shadowdom --> shadowdom --> element
		    
		    String str = "return document.querySelector(\"body > book-app\").shadowRoot.querySelector(\"#input\")";
		    
		    JavascriptExecutor js = (JavascriptExecutor)driver;
		    
		    //DOM HTML to WebElement
		    
		    WebElement bookname = (WebElement)js.executeScript(str);
		    bookname.sendKeys("testing");
		    //bookname.submit();
		    
		    Actions act = new Actions(driver);
		    act.sendKeys(Keys.ENTER).perform();
		    
		   
		    
		    
		   
	}

}
