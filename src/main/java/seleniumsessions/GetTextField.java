package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetTextField {

static WebDriver driver;
	
	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
//		driver.findElement(By.id("input-email")).sendKeys("naveen@gmail.com");
//		
//		String text = driver.findElement(By.id("input-email")).getDomProperty("value");
//	    System.out.println(text);
		
		By emaiID = By.id("input-email");
		getElement(emaiID).sendKeys("naveen@gmail.com");
		String  text = getElementDomPropertyValue(emaiID , "value");
        System.out.println(text);
        
        String Placeholderval = getElementDomAttributeValue(emaiID , "placeholder");
        System.out.println(Placeholderval);
        
	}
	
	public static String getElementDomAttributeValue(By locator , String	attrName) {
		return getElement(locator).getDomAttribute(attrName);
	}
	
	public static String getElementDomPropertyValue(By locator , String	propName) {
		return getElement(locator).getDomAttribute(propName);
	}
	
	public static  WebElement getElement (By locator) {	
		return driver.findElement(locator);
				
		}
		

}
