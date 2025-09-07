package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OpenCartLoginPageTest {

	public static void main(String[] args) {
		
		BrowserUtils brUtil = new BrowserUtils();
		WebDriver driver = brUtil.initDriver("chrome");
		//Login link
		//brUtil.launchUrl("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		//registration Link
		brUtil.launchUrl("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
	
		String title = brUtil.getPageTitle();
		VerificationUtils.verify(title,"Account Login");
		
		//Login form
//        By email = By.id("input-email");   
//        By pwd = By.id("input-password"); 
		
		//Registration Form
		By Fname = By.id("input-firstname");   
	    By Lname = By.id("input-lastname"); 
	    By email = By.id("input-email");   
		By Telephone = By.id("input-telephone"); 
		By pwd = By.id("input-password");
		By ConfmPwd = By.id("input-confirm");
		
		
		
        ElementUtil eleUtil = new ElementUtil(driver);
        
        eleUtil.doSendKeys(Fname, "tom");
        eleUtil.doSendKeys(Lname, "davy");
        eleUtil.doSendKeys(email, "tomdavy@gmail.com");
        eleUtil.doSendKeys(Telephone, "1234567890");
        eleUtil.doSendKeys(pwd, "autotest");
        eleUtil.doSendKeys(ConfmPwd, "autotest");
        
		//brUtil.quitBrowser();
		
		
		
		
		
		

	}

}
