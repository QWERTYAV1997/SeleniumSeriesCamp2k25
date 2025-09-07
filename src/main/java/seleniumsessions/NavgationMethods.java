package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavgationMethods {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com"); //google
		System.out.println(driver.getTitle());
		
		Thread.sleep(1000);
		
		//driver.navigate().to("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		//can use get also ------------------------
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		System.out.println(driver.getTitle()); //Login
		
		Thread.sleep(1000);
		
		driver.navigate().back();
		System.out.println(driver.getTitle());//Google
		
		Thread.sleep(1000);
		
		driver.navigate().forward();
		System.out.println(driver.getTitle());//Login
		
		Thread.sleep(1000);
		
		driver.navigate().back();
		System.out.println(driver.getTitle());//google
		
		Thread.sleep(1000);
		
		driver.navigate().refresh();
		
		
		
		
	}

}
