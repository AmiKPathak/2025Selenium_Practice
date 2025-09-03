package selSessions;

public class VerificationUtil {

	public static boolean verifyEquals(String actualValue, String expectedValue) {
		if (actualValue.equals(expectedValue)) {
			System.out.println("Actual Value: " + actualValue + " is equal to " + expectedValue);
			return true;
		} else {
			System.out.println("Actual Value: " + actualValue + " is not equal to " + expectedValue);
			return false;
		}		
	}

	public static boolean verifyContains(String actualvalue, String fractionvalue) {
		if(actualvalue.contains(fractionvalue)){
		   System.out.println(fractionvalue + " is present in the URL: " + actualvalue);
		   return true;
		} 
		else {
		   System.out.println(fractionvalue + " is not present in the URL: " + actualvalue);
		   return false;
		}
	}
	
	public static boolean verifyEquals(int actualvalue, int fractionvalue) {
		if(actualvalue == fractionvalue){
		   System.out.println(fractionvalue + " is present in the URL: " + actualvalue);
		   return true;
		} 
		else {
		   System.out.println(fractionvalue + " is not present in the URL: " + actualvalue);
		   return false;
		}
	}

}
