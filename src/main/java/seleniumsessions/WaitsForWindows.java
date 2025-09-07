package seleniumsessions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitsForWindows {
	
	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/contact-sales");
		
//		JavaScriptUtil jsUtil = new JavaScriptUtil(driver);
//		jsUtil.scrollPageDown();
		
		Actions act = new Actions(driver);
		act.click(driver.findElement(By.linkText("Data Security Promise"))).perform();
		//driver.findElement(By.linkText("Data Security Promise")).click();
		
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		boolean isWindowOpen = wait.until(ExpectedConditions.numberOfWindowsToBe(2));
		System.out.println(isWindowOpen);
		
		
		
		
		
	}

}
