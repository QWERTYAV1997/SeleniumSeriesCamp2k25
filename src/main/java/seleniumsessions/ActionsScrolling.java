package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsScrolling {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		//driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		driver.get("https://www.amazon.com/");

		Actions act = new Actions(driver);
//        act.sendKeys(Keys.PAGE_DOWN).perform();
//        Thread.sleep(2000);
//        act.sendKeys(Keys.PAGE_UP).perform(); //DOES PARTIAL SCROLLING

		act.sendKeys(Keys.COMMAND).sendKeys(Keys.END).perform();// go to footer
		Thread.sleep(2000);
		// act.sendKeys(Keys.COMMAND).sendKeys(Keys.HOME).perform();//go to footer

		// scroll to specific element
		act
		   .scrollToElement(driver.findElement(By.linkText("Your Ads Privacy Choices")))
				.click(driver.findElement(By.linkText("Help")))
				       .perform();

	}

}
