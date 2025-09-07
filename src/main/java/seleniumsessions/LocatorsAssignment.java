package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsAssignment {
	
	static WebDriver driver ;
	
	 //AC:
	   //1.Open Registration Form On any Browser say (Chrome)
	   //2.Verify all Page URL AND Page titles 
	   //3.Fill all registration details of new user 
	   //4.Click on privacy policy Checkbox
	   //5.Click on continue Button
	   //6.Store text for Successful registration of a user

	public static void main(String[] args) {
		
		//1.Invoke Browser and Verify few Page parameters -------------------------------------------------------------------
		BrowserUtils brUtil = new BrowserUtils();
		brUtil.initDriver("chrome");
		brUtil.launchUrl("https://naveenautomationlabs.com/opencart/index.php?route=account/register");

		String title = brUtil.getPageTitle();
		VerificationUtils.verify(title,"Register Account");
		
		String appUrl = brUtil.getPageUrl();
		VerificationUtils.verifyContains(appUrl , "route=account/register");
		brUtil.quitBrowser();
		
		//2.Launch Registration Page  ---------------------------------------------------------------------------------------
		driver = new ChromeDriver();	
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		  	 
	   //3.Fill all Registration Details via By locators Approach (Xpath Used here) -----------------------------------------
		
		By Fname = By.xpath("//*[@id=\"input-firstname\"]");
	    By LName = By.xpath("//*[@id=\"input-lastname\"]");
		By email = By.xpath("//*[@id=\"input-email\"]");
		By TelePhn =  By.xpath("//*[@id=\"input-telephone\"]");
		By pwd = By.xpath("//*[@id=\"input-password\"]");
		By CnfrmPwd = By.xpath("//*[@id=\"input-confirm\"]");
		
		doSendKeys(Fname , "Abhishek");  
		doSendKeys(LName , "Vyas"); 
		doSendKeys(email , "testerdata@gmail.com");
		doSendKeys(TelePhn , "1234567890");
		doSendKeys(pwd , "tester@1234");
	    doSendKeys(CnfrmPwd , "tester@1234");  
	    
	    //4.Agree Privacy Policy on Clicking Checkbox -----------------------------------------------------------------------
	    By CheckBox =  By.xpath("//*[@id=\"content\"]/form/div/div/input[1]");
	    doClick(CheckBox);
	    
	    //5.Click on Continue Button ----------------------------------------------------------------------------------------
	    By CtnBtn =  By.xpath("//*[@id=\"content\"]/form/div/div/input[2]");
	    doClick(CtnBtn);
	    
	    //6.Verify Successful Account Registration Header -------------------------------------------------------------------
	    By pageHeader =  By.tagName("h1");
	    String header =  doElementGetText(pageHeader);
	    System.out.println("page header is : " + header );
	    
	}
	 
	    //Important Methods -------------------------------------------------------------------------------------------------
	
	public static String doElementGetText(By locator) {
		return getElement(locator).getText();
	}
		
	public  static void doSendKeys(By locator , String value) {
		getElement(locator).sendKeys(value);
		
	}
	
	public static void doClick(By locator) {
		getElement(locator).click();
	}
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

}
