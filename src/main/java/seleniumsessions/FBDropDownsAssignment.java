package seleniumsessions;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FBDropDownsAssignment {

	static WebDriver driver;

	public static void main(String[] args) {
		// if html tag is <select/> we use select class tag
		// if select tag not present than not use select class

		driver = new ChromeDriver();
		driver.get("https://www.facebook.com/r.php");

		By day = By.id("day");
		By month = By.id("month");
		By year = By.id("year");

		List<String> dayLists = getDropDownValueLists(day);
		System.out.println(dayLists);

		List<String> monthLists = getDropDownValueLists(month);
		System.out.println(monthLists);

		List<String> yearList = getDropDownValueLists(year);
		System.out.println(yearList);

	}

	public static List<String> getDropDownValueLists(By Locator) {
		Select select = new Select(getElement(Locator));
		List<WebElement> optionsLists = select.getOptions();
		System.out.println("total no. of options :" + optionsLists.size());

		List<String> optionsValueLists = new ArrayList<String>();
		for (WebElement e : optionsLists) {
			String text = e.getText();
			optionsValueLists.add(text);
		}
		return optionsValueLists;
	}

	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

}
