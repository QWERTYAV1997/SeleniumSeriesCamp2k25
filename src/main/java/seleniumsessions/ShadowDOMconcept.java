package seleniumsessions;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShadowDOMconcept {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://selectorshub.com/iframe-in-shadow-dom/");
		Thread.sleep(3000);
		
		//driver.findElement(By.id("pizza")).sendKeys("veg pizza");  ​
		
		//Browser >> Page >> Shadow Dom >> Shadow Dom >> element
		
		String script = "return document.querySelector(\"#userName\").shadowRoot.querySelector(\"#app2\").shadowRoot.querySelector(\"#pizza\");";
		
		//Gives DOM HTML element --> Type cast to WebElement 
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement pizaname =	(WebElement)js.executeScript(script);
		
		pizaname.sendKeys("Veg Pizza");
		
		
		
		
		

	}

}
