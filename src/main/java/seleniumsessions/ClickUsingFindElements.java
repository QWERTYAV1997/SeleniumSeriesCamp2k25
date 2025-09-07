package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickUsingFindElements {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

		ElementUtil elUtil = new ElementUtil(driver);

		// List<WebElement> footerlist = driver.findElements(By.xpath("//footer//a"));
		// System.out.println("total footer links is : " + footerlist.size());
		//
		// for (WebElement e : footerlist ) {
		// String text = e.getText();
		// System.out.println(text);
		// if( text.equals("Contact Us")) {
		// e.click();
		// break;
		// }
		// }
		//
		//By footerPanelLinks = By.xpath("//footer//a");
		//clickElement(footerPanelLinks , "Contact Us");
		
		By rightPanelLinks = By.className("list-group-item");
		clickElement(rightPanelLinks , "Forgotten Password");
	}

	public static void clickElement(By locator, String eleText) {

		List<WebElement> elelists = driver.findElements(locator);
		System.out.println("total number of elements  : " + elelists.size());

		for (WebElement e : elelists) {
			String text = e.getText();
			System.out.println(text);
			if (text.contains(eleText)) {
				e.click();
				break;
			}

		}

	}
}
