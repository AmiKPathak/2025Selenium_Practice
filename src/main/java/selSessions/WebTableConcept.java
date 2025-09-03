package selSessions;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class WebTableConcept {

	
	static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
		
		driver = new EdgeDriver();
		driver.get("https://selectorshub.com/xpath-practice-page/");
		Thread.sleep(2000);

		selectUser("Joe.Root");
		selectUser("John.Smith");
		
		List<String> JoeInfo = getUserInfoList("Joe.Root");
		System.out.println(JoeInfo);
		List<String> JohnInfo = getUserInfoList("John.Smith");
		System.out.println(JohnInfo);
		
	}
	public static List<String> getUserInfoList(String userName) {
		List<WebElement> userInfoList = driver
				.findElements(By.xpath("//a[text() ='"+userName+"']/parent::td/following-sibling::td"));
		
		System.out.println(userInfoList.size());
		List<String> infoList = new ArrayList<String>(); //PC = 0
		
		for(WebElement e : userInfoList) {
			String text = e.getText();
			System.out.println(text);
			infoList.add(text);
		    }
		    return infoList;
	   }
	public static void selectUser(String userName){	   
		   driver
		     .findElement
		       ((By.xpath("//a[text()='"+userName+"']/parent::td/preceding-sibling::td/input[@type='checkbox']")))
		        .click();
	   
	   
	   
	   
}
}



	
	 
	
	
	
	
	

