package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsSendkeysWithPause {

	// enter value character by character with pauses
	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");

//        WebElement firstName = driver.findElement(By.id("input-firstname"));
//		Actions act = new Actions(driver);
//		
//		String name = "Naveen Automation Labs";
//		char value[] = 	name.toCharArray();
//		
//		for(char ch : value ) {
//			act
//			   .sendKeys(firstName, String.valueOf(ch))
//			       .pause(500).perform();
		// }

		By firstname = By.id("input-firstname");
		doSendkeysWithPause(firstname, "welcome naveen", 200);

	}

	public static void doSendkeysWithPause(By locator, String value, long pauseTime) {
		Actions act = new Actions(driver);
		char val[] = value.toCharArray();
		for (char ch : val) {
			act.sendKeys(getElement(locator), String.valueOf(ch)).pause(pauseTime).perform();
		}

	}

	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

}
