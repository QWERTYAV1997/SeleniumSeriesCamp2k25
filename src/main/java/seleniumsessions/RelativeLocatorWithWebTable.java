package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

import static org.openqa.selenium.support.locators.RelativeLocator.with;;


public class RelativeLocatorWithWebTable {
	
	static WebDriver driver;

	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		driver.get("https://selectorshub.com/xpath-practice-page/");
		
		//selectorUserName("Joe.Root");
		
		WebElement usernameEle = driver.findElement(By.linkText("Joe.Root"));		
	    String aboveplayer =  driver.findElement(with(By.tagName("a")).above(usernameEle)).getText();		
        System.out.println(aboveplayer);
        
        String belowplayer =  driver.findElement(with(By.tagName("a")).below(usernameEle)).getText();		
        System.out.println(belowplayer);
        
        String rightUserRole =  driver.findElement(with(By.tagName("td")).toRightOf(usernameEle)).getText();		
        System.out.println(rightUserRole);
		
        List<WebElement> belowLinks =  driver.findElements(with(By.tagName("a")).below(usernameEle));
        System.out.println(belowLinks.size());
        
        for(WebElement e : belowLinks) {
        	System.out.println(e.getText());
        }
        
	}
	
	public static void selectorUserName(String name) {
	
	WebElement usernameEle = driver.findElement(By.linkText(name));
    driver.findElement(RelativeLocator.with(By.name("chkSelectRow[]")).toLeftOf(usernameEle)).click();
	}
}
