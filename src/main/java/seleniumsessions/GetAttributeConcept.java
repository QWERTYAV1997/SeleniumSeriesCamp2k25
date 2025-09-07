package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetAttributeConcept {

	static WebDriver driver;
	
	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
	
//        String hrefval = 
//        		driver.findElement(By.linkText("Forgotten Password")).getDomAttribute("href");
//        System.out.println(hrefval);
//       
//        String classval =         
//                driver.findElement(By.linkText("Forgotten Password")).getDomAttribute("class");
//        System.out.println(classval);//null
//        
//        String classname =         
//                driver.findElement(By.linkText("Forgotten Password")).getDomProperty("className");
//        System.out.println(classname);
		
		String placeholderVal = driver.findElement(By.id("input-email")).getDomAttribute("placeholder");
		System.out.println(placeholderVal);
		
		String outerHTML = driver.findElement(By.id("input-email")).getDomProperty("outerHTML");
		System.out.println(outerHTML);
		
		
		
		
		
		
		
		
	}

}
