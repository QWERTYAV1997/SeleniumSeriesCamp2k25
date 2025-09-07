package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class TestingDriver {

	public static void main(String[] args) {
		
		//3 browsers opens
		WebDriver driver = new ChromeDriver();
		driver = new ChromeDriver();
		driver = new ChromeDriver();
//		driver = new FirefoxDriver();//current driver position on FireFox
//		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login"); //URL entered on 3rd browser	
//		driver.quit(); //only close third stances by driver
//		driver.close();
		
		WebDriver driver1 = new FirefoxDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login"); //URL entered on 3rd browser	
		driver1.get("https://match.com/"); //URL entered on 3rd browser	
		driver.quit();
		driver1.quit();
		
		
		
		
		
		
	}

}
