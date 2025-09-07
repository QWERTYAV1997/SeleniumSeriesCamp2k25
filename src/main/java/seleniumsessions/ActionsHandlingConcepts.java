package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsHandlingConcepts {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.get("https://www.spicejet.com/");

		// Actions act = new Actions(driver);
		// WebElement addons = driver.findElement(By.xpath("//div[text()='Add-ons']"));

		// 1.
		// act.moveToElement(addons).perform();
		// 2.
		// act.moveToElement(addons).build().perform();

//		Thread.sleep(4000);
//		driver.findElement(By.xpath("//div[text()='Visa Services']")).click();

		By parentMenu = By.xpath("//div[text()='Add-ons']");
		By childmenu = By.xpath("//div[text()='Visa Services']");

		menuSubMenuHandlinglevel2(parentMenu, childmenu);
		
		//???????????????ASSIGNMENT CHECK SAME ON NAVEEN AUTOMATION LABS???????????????

	}

	public static void menuSubMenuHandlinglevel2(By parentMenu, By childmenu) throws InterruptedException {
		Actions act = new Actions(driver);
		act.moveToElement(getElement(parentMenu)).perform();
		Thread.sleep(2000);
		driver.findElement(childmenu).click();
	}

	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

}
