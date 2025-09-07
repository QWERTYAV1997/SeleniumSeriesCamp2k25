package seleniumsessions;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class AmazonAccessibilityActionAssignment {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.com/");

		Actions act = new Actions(driver);

		act.sendKeys(Keys.TAB).pause(500).sendKeys(Keys.TAB).pause(500).sendKeys(Keys.TAB).pause(500).sendKeys(Keys.TAB)
				.pause(500).sendKeys(Keys.TAB).pause(500).sendKeys("macbook").pause(500).sendKeys(Keys.ENTER).pause(500)
				.build().perform();

		System.out.println("Succesfully searched product");

	}

}
