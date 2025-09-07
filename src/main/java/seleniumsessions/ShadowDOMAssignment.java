package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShadowDOMAssignment {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();//browser 
		driver.get("https://books-pwakit.appspot.com/");
		Thread.sleep(3000);
		
		String script = "return document.querySelector(\"body > book-app\").shadowRoot.querySelector(\"#input\")";

		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement teaName = (WebElement)js.executeScript(script);
		teaName.sendKeys("Novel");
		
		

	}

}
