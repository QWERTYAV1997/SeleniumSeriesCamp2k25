package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsConcepts {
	
	 static WebDriver driver; 

	public static void main(String[] args) {

    driver  = new ChromeDriver();
    driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
    
    //1. id : unique Attribute
    //driver.findElement(By.id("input-email")).sendKeys("test@gmail.com");
    //driver.findElement(By.id("input-password")).sendKeys("test@123");
    
    //----------------------------------------------------------
    
    //2.name : attribute can be duplicate
    //driver.findElement(By.name("email")).sendKeys("test@gmail.com");
    //driver.findElement(By.name("password")).sendKeys("test@123");

    //----------------------------------------------------------
    
    //3.className : attribute can be duplicate
    //will use only if class name is unique
    //driver.findElement(By.className("form-control")).sendKeys("test@gmail.com");
	//driver.findElement(By.className("img-responsive")).click();
	
    //By imageLogo = By.className("img-responsive"); 
    //doClick(imageLogo);
 
    //----------------------------------------------------------
    
    //4.xpath : its Not an attribute ; its an address of element in the DOM
//    driver.findElement(By.xpath("//*[@id=\"input-email\"]")).sendKeys("test@gmail.com");
//    driver.findElement(By.xpath("//*[@id=\"input-password\"]")).sendKeys("test@123");
//    driver.findElement(By.xpath("//*[@id=\"content\"]/div/div[2]/div/form/input")).click();
	
//     By email = By.xpath("//*[@id=\"input-email\"]");
//     By pwrd =  By.xpath("//*[@id=\"input-password\"]");
//     By LoginBtn = By.xpath("//*[@id=\"content\"]/div/div[2]/div/form/input");
//    
    
//     doSendKeys(email , "test@gmail.com");
//     doSendKeys(pwrd , "test@123");
//     doClick(LoginBtn);
       
 
    //----------------------------------------------------------

    
    //5. cssSelector : not an attribute but a locator 
    
//     driver.findElement(By.cssSelector("#input-email")).sendKeys("test@gmail.com");
//     driver.findElement(By.cssSelector("#input-password")).sendKeys("test@123");
//     driver.findElement(By.cssSelector("#content > div > div:nth-child(2) > div > form > input")).click();
    
//     By email = By.cssSelector("#input-email");
//     By pwrd =  By.cssSelector("#input-password");
//     By LoginBtn = By.cssSelector("#content > div > div:nth-child(2) > div > form > input");
//  
//     doSendKeys(email , "test@gmail.com");
//     doSendKeys(pwrd , "test@123");
//     doClick(LoginBtn);
    
    //----------------------------------------------------------
    
    //6.LinkText : htmltag <a> it only works for Link
    
    //driver.findElement(By.linkText("About Us")).click();
    //driver.findElement(By.linkText("Forgotten Password")).click();
    
//    By ForgotPwdLink = By.linkText("Forgotten Password");
//    doClick(ForgotPwdLink);
    
  //----------------------------------------------------------
    
    //7.Partial Linktest : only for Links
    //driver.findElement(By.partialLinkText("Forgotten")).click();
    //driver.findElement(By.partialLinkText("Password")).click();
    
    //8.By . Tag Name 
//   String header =  driver.findElement(By.tagName("h2")).getText();
//    System.out.println(header);
    
  By pageHeader =  By.tagName("h2");
  String header =  doElementGetText(pageHeader);
  System.out.println("page header is : " + header );
    
    
      // Native locators in Selenium : 
     // id , className , xpath , cssselector , linktext , partiallinkText , tagname
    
    
	}
	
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
