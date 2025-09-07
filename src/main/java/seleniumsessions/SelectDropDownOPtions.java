package seleniumsessions;

import java.util.ArrayList;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDownOPtions {

	static WebDriver driver;

	public static void main(String[] args) {
		// if html tag is <select/> we use select class tag
		// if select tag not present than not use select class

		driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/contact-sales");

		By country = By.id("Form_getForm_Country");
		By employee = By.id("Form_getForm_NoOfEmployees");

//		WebElement countryele = driver.findElement(country);
//		Select selectCountry = new Select(countryele);
//		List<WebElement> optionsList = selectCountry.getOptions(); // For local variables use ctrl+2
//		int totaloptions = optionsList.size();
//		System.out.println("total countries" + totaloptions);
//
//		if (totaloptions == 233) {
//			System.out.println("options count is correct");
//		}
//
//		for (WebElement e : optionsList) {
//			String text = e.getText();
//			System.out.println(text);
//		}

		List<String> CountryLists = getDropDownValueLists(country);
		System.out.println(CountryLists);

		List<String> employeeLists = getDropDownValueLists(employee);
		System.out.println(employeeLists);

	}
	
	public static int getDropDownOptionsCount(By Locator) {
        Select select = new Select(getElement(Locator));
		return select.getOptions().size();
		
		
	}
	

	public static List<String> getDropDownValueLists(By Locator) {
		Select select = new Select(getElement(Locator));
		List<WebElement> optionsLists = select.getOptions();
		System.out.println("total no. of options" + optionsLists.size());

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
