package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticWebTable {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.get("https://www.w3schools.com/html/html_tables.asp");
		Thread.sleep(4000);

		// *[@id="customers"]/tbody/tr[2]/td[1]
		// or
		// >>//table[@id="customers"]/tbody/tr[2]/td[1]
		// table[@id="customers"]//tr
		// *[@id="customers"]/tbody/tr[3]/td[1]

		getTabledata(1);
		getTabledata(2);
		getTabledata(3);

	}

	public static void getTabledata(int columnNumber) {

		String beforexpath = "//table[@id=\"customers\"]/tbody/tr[";
		String afterxpath = "]/td[" + columnNumber + "]";

		int rowcount = driver.findElements(By.xpath("//table[@id=\"customers\"]//tr")).size();

		for (int row = 2; row <= rowcount; row++) {
			String xpath = beforexpath + row + afterxpath;
			String text = driver.findElement(By.xpath(xpath)).getText();
			System.out.println(text);
		}

	}

}
