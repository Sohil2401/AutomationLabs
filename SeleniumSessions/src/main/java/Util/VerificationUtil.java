package Util;

public class VerificationUtil {

	public static boolean verifyEquals(String actualValue, String expectedValue) {
		if (actualValue.equals(expectedValue)) {
			System.out.println("Actual Value : "+actualValue+" contains Expected value : "+expectedValue);
			return true;}
		else {
			System.out.println("Actual Value : "+actualValue+" dose not contains Expected value : "+expectedValue);
			//throw new RuntimeException("====Test Fail====");
			return false;
			}
	}

	public static boolean verifyContains(String actualValue, String expectedValue) {
		if (actualValue.contains(actualValue)) {
			System.out.println("Actual Value : "+actualValue+" is equal to Expected value : "+expectedValue);
			return true;
			}
		else {
			System.out.println("Actual Value : "+actualValue+" not equal to Expected value : "+expectedValue);
			return false;}
	}

}
