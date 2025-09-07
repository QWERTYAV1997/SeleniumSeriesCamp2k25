package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SelectDropDownWithoutSelect {

	static WebDriver driver;

	public static void main(String[] args) {

		// Select#Form_getForm_Country>option

		// Select tag drop down
		// select the value from drop down without using select class

		driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/contact-sales");

		By countryOptions = By.cssSelector("Select#Form_getForm_Country>option");
		selectDropdownvalue(countryOptions, "India");

		By empOptions = By.cssSelector("Select#Form_getForm_NoOfEmployees>option");
		selectDropdownvalue(empOptions, "11 - 50");

	}

	public static void selectDropdownvalue(By locator, String value) {

		List<WebElement> selectele = driver.findElements(locator);

		System.out.println(selectele.size());

		for (WebElement e : selectele) {
			String text = e.getText();
			if (text.contains(value)) {
				e.click();
				break;

			}

		}

	}
}