package seleniumsessions;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitlyWaitsConcept {

	static WebDriver driver;

	public static void main(String[] args) {

		// Explicit wait concept :
		// WebDriverwait(c) >>extends >>
		// FluentWait(Class){until()} >> Implement >> wait(I)+until();

		// Explicit wait :
		// can apply for a specific element
		// can apply as global wait
		// can be applied on all non web elements
		// alerts , url , title , windows

		WebDriver driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

		By emailID = By.id("input-email");
		By pwd = By.id("input-password");
		By loginbtn = By.xpath("//input[@value='Login']");

//		WebDriverWait wait = new WebDriverWait(driver , Duration.ofSeconds(10));
//      WebElement emailele = wait.until(ExpectedConditions.presenceOfElementLocated(emailID));
		// emailele.sendKeys("naveen@open.com");
//        
//      driver.findElement(pwd).sendKeys("naveen@123");
//		driver.findElement(loginbtn).click();	

		waitForElementPresence(emailID, 10).sendKeys("naveen@gmail.com");
		getElement(pwd).sendKeys("naveen@123");
		getElement(loginbtn).click();
	}

	public static WebElement waitForElementPresence(By locator, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));

	}
	
	//An expectation for checking that an element is present on the DOM of a page. This does notnecessarily mean that the element is visible.

	public static WebElement waitForElementVisible(By locator, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

	}
	
	//visibility : An expectation for checking that an element is present on the DOM of a page and visible.Visibility means that the element is not only displayed 
	//but also has a height and width that isgreater than 0.

	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

}