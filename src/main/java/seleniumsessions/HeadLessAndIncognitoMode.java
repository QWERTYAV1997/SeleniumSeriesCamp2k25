package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class HeadLessAndIncognitoMode {

	public static void main(String[] args) {

		// headless mode - in which no browser is on and testing happening behind it
		// adv. 1.speed 2.useful in ci-cd pipelines used in linux

		// ChromeOptions co = new ChromeOptions(); //for headless mode only
		// co.addArguments("---headless-----");
		//Not works for Edge
		//safari does not support headless mode 

//		FirefoxOptions fo = new FirefoxOptions();
//		//fo.addArguments("---headless-----");
//		WebDriver driver = new FirefoxDriver(fo);
//		fo.addArguments("---incognito-----");
		
		EdgeOptions fo = new EdgeOptions();
		WebDriver driver = new EdgeDriver(fo);
		fo.addArguments("---inPrivate-----");
		
		
		//WebDriver driver = new ChromeDriver(co);
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		

		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		driver.quit();

	}

}
