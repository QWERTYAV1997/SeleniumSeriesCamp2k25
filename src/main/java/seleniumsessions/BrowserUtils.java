package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class BrowserUtils {
	
	WebDriver driver;
	
	public WebDriver initDriver(String browserName) {
		
		
		System.out.println("browser name : " + browserName);
		
		switch (browserName.toLowerCase().trim()) {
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
			default : 
				System.out.println("Pls pass the right browser....");
				throw new BrowserExceptions("------INVALID------");		
		
	} 
		return driver;
	}	
	
	public void launchUrl(String url) {
		System.out.println("application url : "  + url);
		
		if (url == null) {
			throw new BrowserExceptions("<------INVALID browser : url can not be null------>");						
		}
				
		if (url.indexOf("http")!= 0) {
			throw new BrowserExceptions("<------INVALID APP URL : https is missing------>");				
		}
		
		driver.get(url);
	}	
	
	public String getPageUrl() {
		return driver.getCurrentUrl();
	}
	
	public String getPageTitle() {
		return driver.getTitle();
	}
	
	public void quitBrowser() {
		driver.quit();
	}
	
	
	
	
	
	
	
	
	
	

}
