package seleniumsessions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitlyWaitConcept {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

		// Implicit wait method :-
		// 1. Its global wait and once applied throughout session and applicable only
		// for web elements
		// It's not applicable for non web-elements --> title , URL , alerts and windows

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//login page wait for 10 secs
		driver.findElement(By.id("input-email")).sendKeys("test123@gmail.com");
		driver.findElement(By.id("input-password")).sendKeys("test@123");
		driver.findElement(By.xpath("//input[@value='Login']")).click();
        
		//home page wait for 5 secs
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		//cart page : nullification of implicit waits and it is not used in framework hence ignore it.
		
		
		
		
		
		
		
		
		
	}

}
