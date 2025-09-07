package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementConcepts {
	
	static WebDriver driver ;

	public static void main(String[] args) {
	
    driver = new ChromeDriver();
	//driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
	driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
			
	//Create a web element (FE)+ perform an action on it(isDisplayed , click/drop/button , getText etc.)
	
	//1st Approach - NOT MUCH USED 
//	 driver.findElement(By.id("input-email")).sendKeys("tom@gmail.com"); //By is a class	
//	 driver.findElement(By.id("input-password")).sendKeys("autotest");
	
	//-------------------------------------------------

	//2nd Approach
//     WebElement emailEle = driver.findElement(By.id("input-email")); //By is a class	
//     WebElement pwdEle = driver.findElement(By.id("input-password"));
//     emailEle.sendKeys("tom@gmail.com");
//     pwdEle.sendKeys("autotest");
	
	//-------------------------------------------------
		
	//3rd Approach : By Locator Approach 
//	By email = By.id("input-email");   //id is a method 
//	By pwd = By.id("input-password");  //return type of id is By : Here we can not hit the server 
//		
//	WebElement emailEle = driver.findElement(email); //FE Returns webelement and here we hit the server 
//	WebElement pwdEle = driver.findElement(pwd);  //FE Returns webelement
//	  emailEle.sendKeys("tom@gmail.com");      
//      pwdEle.sendKeys("autotest");	
		
	//-------------------------------------------------
	
	//4th Approach : By locator + general util(methods)
	//CODE OPTIMIZTION IS MORE IN THIS APPROACH BEST ONE SO FAR 
	
//	  By email = By.id("input-email");   
//    By pwd = By.id("input-password");  
//    getElement(email).sendKeys("tom@gmail.com"); 
//    getElement(pwd).sendKeys("autotest"); 
	
	//-------------------------------------------------
	
	//5TH Approach : By locator + generic util(method) - getElement ,  sendkeys()
//	   By email = By.id("input-email");   
//     By pwd = By.id("input-password"); 
//     
//     doSendKeys(email ,"tom@gmail.com" );
//     doSendKeys(pwd , "autotest");
	
	//-------------------------------------------------
	
	//6th Approach : By locator + generic util(method) - getElement in ElementUtil class ,  doSendKeys()
	
	//Login Page
//	By email = By.id("input-email");   
//    By pwd = By.id("input-password");  
	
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
	
	
	
	
	}
	
//	public static void doSendKeys(By locator , String value) {
//		getElement(locator).sendKeys(value);
//		
//	}
//
//	public static WebElement getElement (By locator) {	
//	return driver.findElement(locator);
//			
//	}
//	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
