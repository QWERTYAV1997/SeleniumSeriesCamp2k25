package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsMoveToElementLevel4Bigbasket {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.get("https://www.bigbasket.com/");

		// Level-1
		By menuLevel1 = By.xpath("(//span[text()='Shop by'])[2]");
		// Level-2
		By menuLevel2 = By.linkText("Beverages");
		// Level-3
		By menuLevel3 = By.linkText("Tea");
		// Level-4
		By menuLevel4 = By.linkText("Green Tea");

		//menuSubmenuLevel4handling(menuLevel1,menuLevel2, menuLevel3, menuLevel4);
		
		ElementUtil eleUtil = new ElementUtil(driver);
		eleUtil.menuSubmenuLevel4handling(menuLevel1, menuLevel2, menuLevel3, menuLevel4  , "click");
		
		
	}

	public static void menuSubmenuLevel4handling(By menuLevel1, By menuLevel2, By menuLevel3, By menuLevel4)
			throws InterruptedException {

		driver.findElement(menuLevel1).click();
		Thread.sleep(1000);
		Actions act = new Actions(driver);
		act.moveToElement(driver.findElement(menuLevel2)).perform();
		Thread.sleep(1000);
		act.moveToElement(driver.findElement(menuLevel3)).perform();
		Thread.sleep(1000);
		driver.findElement((menuLevel4)).click();
	}

}
