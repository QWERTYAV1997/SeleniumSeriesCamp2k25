package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaleElementException {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");// DOM v1
		By emailID = By.id("input-email");

		// DOM V1
		WebElement usernameEle = driver.findElement(emailID);
		// DOM V1
		usernameEle.sendKeys("teste123@gmail.com");													
		driver.navigate().refresh(); //back and forward and refresh intealy
		// DOM V2

		// recreate the element once again
		usernameEle = driver.findElement(emailID);

		// DOM V1--->//DOM V2
		usernameEle.sendKeys("naveen@gmail.com");
	}

}
