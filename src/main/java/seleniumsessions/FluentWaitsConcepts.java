package seleniumsessions;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FluentWaitsConcepts {

	static WebDriver driver;

	public static void main(String[] args) {

		// Wait(I) - Until method;
		// Fluent wait class : until()+other methods
		// WebDriver wait (c) : No Individual methods + can inherit from fluent wait
		// class

		// Can say every WebDriver wait IS-A fluent wait
		driver = new ChromeDriver();
		driver.get("https://classic.freecrm.com/index.html");

		By username = By.name("username11");

//		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(10))
//				// wait is written with fluent wait features
//				.pollingEvery(Duration.ofSeconds(2)).ignoring(NoSuchElementException.class) // Default polling time is
//																							// 500ms
//				.ignoring(StaleElementReferenceException.class).withMessage("==Element not present on page==");
//		WebElement usernameEle = wait.until(ExpectedConditions.visibilityOfElementLocated(username));
//		usernameEle.sendKeys("uiautomation");

		waitForElementVisibleWithFluentWait(username, 10, 2).sendKeys("uiautomation");

	}

	// WebDriverWait is written with fluent wait features

//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		wait.pollingEvery(Duration.ofSeconds(10)).ignoring(NoSuchElementException.class)
//		.ignoring(StaleElementReferenceException.class).withMessage("==Element not present on the page==");
//		
//		WebElement usernameEle = wait.until(ExpectedConditions.visibilityOfElementLocated(username));
//		usernameEle.sendKeys("uiautomation");
	
	
	
	
	//********************FLUENT WAIT UTILS*********************************

	public static WebElement waitForElementVisibleWithFluentWait(By locator, int timeout, int pollingtime) {

		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(timeout))
				// wait is written with fluent wait features
				.pollingEvery(Duration.ofSeconds(pollingtime)).ignoring(NoSuchElementException.class) // Default
																										// polling//
																										// time is 500ms
				.ignoring(StaleElementReferenceException.class).withMessage("==Element not visible on page==");

		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	public static WebElement waitForElementPresenceFluentWait(By locator, int timeout, int pollingtime) {

		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(timeout))
				// wait is written with fluent wait features
				.pollingEvery(Duration.ofSeconds(pollingtime)).ignoring(NoSuchElementException.class) // Default polling
																										// time is //
																										// 500ms
				.ignoring(StaleElementReferenceException.class).withMessage("==Element not present on page==");

		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	}

}
