package seleniumsessions;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShadowDOMinsideiFrame {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();//browser 
		driver.get("https://selectorshub.com/shadow-dom-in-iframe/");//app page
		Thread.sleep(3000);
		
		//Browser >> Page >> iFrame >> Shadow Dom >> element
		
		driver.switchTo().frame("pact");
		
		String script = "return document.querySelector(\"#snacktime\").shadowRoot.querySelector(\"#tea\");";

		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement teaName = (WebElement)js.executeScript(script);
		teaName.sendKeys("masala tea");
		
		
		
		
	}

}
