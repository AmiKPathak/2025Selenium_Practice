package selSessions;

public class LoginPageTest {

	public static void main(String[] args) {
	
		BrowserUtil brUtil = new BrowserUtil();
		
			brUtil.initDriver("edge");
			
			brUtil.launchUrl("https://www.facebook.com/");
			
			String title = brUtil.PageTitle();
			
			VerificationUtil.verifyEquals(title, "Facebook – log in or sign up");

			String pageURL = brUtil.getPageUrl();
			
			VerificationUtil.verifyContains(pageURL, "facebook");
			
			brUtil.quitBrowser();
		  
		
		
		
		
		
		

	}

}
