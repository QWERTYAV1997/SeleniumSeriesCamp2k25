package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchHrefValueOfLinks {

static WebDriver driver;
	
	public static void main(String[] args) {
		//Fetch total number of links
		//Print each link text on the console
		
		driver = new ChromeDriver();
		//driver.get("https://www.amazon.in/");
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		List<WebElement> Linklist =  driver.findElements(By.tagName("a"));
		
		for ( WebElement  e : Linklist) {
			String hrefval = e.getDomAttribute("href");
			String text = e.getText();
			System.out.println(text + ":::" + hrefval);
		}
		
		
		
		

	}

}
