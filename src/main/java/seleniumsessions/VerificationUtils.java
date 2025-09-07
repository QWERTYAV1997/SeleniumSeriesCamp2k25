package seleniumsessions;

public class VerificationUtils {
	
	public static boolean verify(String actualValue , String expectedValue) {
		if (actualValue.equals(expectedValue)) {
			System.out.println("actual value "+ actualValue + " is equal to " + expectedValue);
			return true;
		}
		else {
			System.out.println("actual value "+ actualValue + " is not equal to " + expectedValue);
		    return false;
		}
	}
	
	public static boolean verifyContains(String actualValue , String fractionalValue ) {
		
		if (actualValue.contains(fractionalValue)) {
			System.out.println("fraction value : "+ fractionalValue + " is present in :"+ actualValue );
		return true;
		
	}
	return false;
	
	

}}
