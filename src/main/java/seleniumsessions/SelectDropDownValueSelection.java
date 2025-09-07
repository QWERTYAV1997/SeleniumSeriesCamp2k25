package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDownValueSelection {

	static WebDriver driver;

	public static void main(String[] args) {

		// INTERVIEW QUESTION:
		// 1.Select tag drop down menu
		// 2.Select value from drop-down without select class methods
		// Not use byIndex , byValue , byVisibletext

		driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/contact-sales");

		By country = By.id("Form_getForm_Country");
		By employee = By.id("Form_getForm_NoOfEmployees");

			WebElement countryele = driver.findElement(country);

		Select select = new Select(countryele);

		List<WebElement> countryOptions = select.getOptions();

		for (WebElement e : countryOptions) {
			String text = e.getText();
			if (text.contains("India")) {
				e.click();
				break;
			}

		}

	}

}
