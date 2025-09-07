package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SendKeysMethods {
	
	static WebDriver driver ;

	public static void main(String[] args) {

		driver = new ChromeDriver();	
//		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");			
//	
//		String email = "naveen@gmail.com";
//		StringBuilder emailBuilder = new StringBuilder("tom@gmail.com");
//		StringBuffer emailBuffer  = new StringBuffer ("test@gmail.com");
//		driver.findElement(By.id("input-email")).sendKeys(email,emailBuilder,emailBuffer);
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		String fname = "Naveen";
		String midname = "Automation";
		String lname  = "Labs";
		
        driver.findElement(By.id("input-firstname")).sendKeys(fname , " " ,  midname , " " , lname);
        
        //null is not allowed
       // driver.findElement(By.id("input-lastname")).sendKeys(null);
        
        By lastname = By.id("input-lastname");
        ElementUtil eleUtil = new ElementUtil(driver);
        eleUtil.doSendKeys(lastname, "testing");
        
	}

	//sendKeys:
	//single value allowed 
	//multiple values allowed 
	//String , String buffer , String builder allowed
	//null not allowed 
	//space , blank is allowed 
	
	
	
	
	
}
