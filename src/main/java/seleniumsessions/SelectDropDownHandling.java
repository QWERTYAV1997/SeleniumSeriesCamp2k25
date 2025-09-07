package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDownHandling {

	static WebDriver driver;

	public static void main(String[] args) {
		// if html tag is <select/> we use select class tag
		// if select tag not present than not use select class

		driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/contact-sales");

		By country = By.id("Form_getForm_Country");
		By employee = By.id("Form_getForm_NoOfEmployees");

		WebElement countryele = driver.findElement(country);

		Select select = new Select(countryele);
		select.selectByIndex(5);
		// select.selectByVisibleText("Angola");
		select.selectByValue("India");

//      Month 1 to 12 / Days drop down : are fixed
//		WebElement empele = driver.findElement(employee);
//		Select select_emp = new Select(empele);
//		select_emp.selectByVisibleText("11 - 50");

//		doSelectByIndex(country, 5);
//		doSelectByIndex(employee, 2);
		
		doSelectByVisibletext(country , "India");
		doSelectByVisibletext(employee , "200 - 1,000");

	}

	public static void doSelectByIndex(By locator, int index) {
		Select select = new Select(getElement(locator));
		select.selectByIndex(index);
	}

	public static void doSelectByVisibletext(By locator, String eletext) {
		Select select = new Select(getElement(locator));
		select.selectByVisibleText(eletext);
	}
	
	public static void doSelectByValue(By locator, String value) {
		Select select = new Select(getElement(locator));
		select.selectByVisibleText(value);
	}

	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

}
