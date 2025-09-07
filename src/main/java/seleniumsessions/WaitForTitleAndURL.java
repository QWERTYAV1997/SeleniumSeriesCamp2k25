package seleniumsessions;

import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class WaitForTitleAndURL {

	static WebDriver driver;

	public static void main(String[] args) {

		// url .. title .. loading checking

		driver = new ChromeDriver();
		driver.get("https://classic.freecrm.com/index.html");
		
//		String title = waitForTitleContains("Free CRM software for customer relationship",5);
//		System.out.println(title);
// 		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//		boolean isTitlepresent = wait.until(ExpectedConditions.titleContains("Free CRM software for customer relationship"));
//
//		System.out.println(isTitlepresent);
//		
//		if (isTitlepresent){
//			System.out.println(driver.getTitle());
//		}	
		
		String title1 = waitForTitleIs("Free CRM Software for customer relationship management, sales and support",5);
		System.out.println(title1);

	}

	public static String waitForTitleContains(String fractionTitlevalue, int timeout) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		try {
			wait.until(ExpectedConditions.titleContains(fractionTitlevalue));
			return driver.getTitle();
		} catch (TimeoutException e) {
			System.out.println("expected title value" + fractionTitlevalue + "is not present");
		}
		return driver.getTitle();
	}
	
	public static String waitForTitleIs(String expectedTitlevalue, int timeout) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		try {
			wait.until(ExpectedConditions.titleIs(expectedTitlevalue));
			return driver.getTitle();
		} catch (TimeoutException e) {
			System.out.println("expected title value " + expectedTitlevalue + " is not present");
		}
		return driver.getTitle();
	}
	
	public static String waitForURLIs(String expectedURLvalue, int timeout) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		try {
			wait.until(ExpectedConditions.urlToBe(expectedURLvalue));
			return driver.getTitle();
		} catch (TimeoutException e) {
			System.out.println("expected URL value " + expectedURLvalue + " is not present");
		}
		return driver.getCurrentUrl();
	}
	
	public static String waitURLContains(String fractionURLvalue, int timeout) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		try {
			wait.until(ExpectedConditions.urlContains(fractionURLvalue));
			return driver.getTitle();
		} catch (TimeoutException e) {
			System.out.println("expected title value" + fractionURLvalue + "is not present");
		}
		return driver.getTitle();

}
	}
