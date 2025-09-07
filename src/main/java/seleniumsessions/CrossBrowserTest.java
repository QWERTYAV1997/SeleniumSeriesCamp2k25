package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class CrossBrowserTest {
	
	static WebDriver driver;

	public static void main(String[] args) {
		
		String browser = "CHROME";
		
		switch (browser.toLowerCase().trim()) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;
		case "safari":
			driver = new SafariDriver();
			break;
			
		default:
			System.out.println("Pls pass right browser name...."+browser);
			throw new BrowserExceptions("===Invalid browser===");
	
		}
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
	
		String title  = driver.getTitle();
		System.out.println("Page title is : " + title);
		
		if(title.equals("Account Login")) {
			System.out.println("title is correct...PASS");
		}
		else {
			System.out.println("title is incorrect...FAIL");
		}
		
		String pageUrl =  driver.getCurrentUrl();
		System.out.println(pageUrl);
		
		if(pageUrl.contains("route=account/login")) {
			System.out.println("url is correct -- PASS");
		}
		else {
			System.out.println("url is incorrect --- FAIL");
		}
		
		driver.quit();
		
		
		
		
		
		
		
		

	}

}
