package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExecutorTest {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		// driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

		driver.get("https://classic.freecrm.com/");

		// we are doing here WebDriver interface to JavascriptExecutor interface Casting

//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		String title = js.executeScript("return document.title").toString();
//		System.out.println(title);
//		driver.quit();

		JavaScriptUtil jsUtil = new JavaScriptUtil(driver);

//		String title = jsUtil.getTitleByJS();
//		System.out.println(title);
//		System.out.println(jsUtil.getURLByJS());
//		jsUtil.generateAlert("this is login page");

//		String pageText = jsUtil.getPageInnerText(); // document.documentElement.innerText
//
//		System.out.println(pageText);
//
//		if (pageText.contains("Calls & Voice")) {
//			System.out.println("PASS");
//		}
		
//		jsUtil.scrollPageDown();
//		Thread.sleep(2000);
//		jsUtil.scrollPageUp();
		
//		WebElement element = driver.findElement(By.xpath("//h3[text()='Companies & Contacts']"));
//		jsUtil.scrollIntoView(element);
//
//		WebElement username = driver.findElement(By.name("username"));
//		WebElement password = driver.findElement(By.name("password"));
//		
//		jsUtil.drawBorder(username);
//		jsUtil.drawBorder(element);
//	
//		WebElement loginForm = driver.findElement(By.name("loginForm"));
//		jsUtil.drawBorder(loginForm);
//		
//		jsUtil.flash(username);
//		username.sendKeys("apiautomation");
//		jsUtil.flash(password);
//		password.sendKeys("apiautomation@123");
//		
//		jsUtil.flash(loginForm);
		
		//Follow : 
		// 1. webelement click
		// 2. action click
		// 3. js click 
		
		WebElement forgotPwdLink = driver.findElement(By.linkText("Forgot Password?"));
				jsUtil.clickElementByJS(forgotPwdLink);
		
		//DO ASSIGNMENT ON AMAZON . COM FOR BORDERS AND JS SCRIPTS ?
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
