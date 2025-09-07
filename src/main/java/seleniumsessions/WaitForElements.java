package seleniumsessions;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitForElements {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver(); // browser - Chrome
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");// page

		By footer = By.cssSelector("footer a");

		List<WebElement> footersLists = WaitForElementsPresence(footer, 10);
		System.out.println(footersLists.size());
	}

	public static List<WebElement> WaitForElementsPresence(By locator, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));

		// presenceOfAllElementsLocatedBy - An expectation for checking if the given
		// text is present in the specified element.
	}

	public static List<WebElement> WaitForElementsVisible(By locator, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.visibilityOfAllElements());

		/**
		 * An expectation for checking that all elements present on the web page that
		 * match the locator are visible. Visibility means that the elements are not
		 * only displayed but also have a height and width that is greater than 0.
		 */
	}

}
