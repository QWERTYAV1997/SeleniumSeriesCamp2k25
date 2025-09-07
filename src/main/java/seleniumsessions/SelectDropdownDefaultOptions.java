package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropdownDefaultOptions {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/contact-sales");

		By country = By.id("Form_getForm_Country");
		By employee = By.id("Form_getForm_NoOfEmployees");

		// WebElement countryele = driver.findElement(country);
		WebElement emply = driver.findElement(employee);

//		Select selectcountry = new Select(countryele);
//		String defaultvalue = selectcountry.getFirstSelectedOption().getText();
//		System.out.println(defaultvalue);
//
//		Select selectemp = new Select(emply);
//		String defaultvalueemp = selectemp.getFirstSelectedOption().getText();
//		System.out.println(defaultvalueemp);

		if (getFirstSelecteddropdownoption(country).contains("Country")) {
			System.out.println("Pass");
		}

		if (getFirstSelecteddropdownoption(employee).contains("Number of Employees")) {
			System.out.println("Pass");
		}

	}

	public static String getFirstSelecteddropdownoption(By locator) {
		Select select = new Select(getElement(locator));
		return select.getFirstSelectedOption().getText();
	}

	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

}
