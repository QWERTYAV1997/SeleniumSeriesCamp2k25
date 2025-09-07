package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementIsPresent {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

		By emailID = By.id("input-email");
		By forgotpwrdLink = By.linkText("Forgotten Password");

//	   List<WebElement> eleList = driver.findElements(emailID); //Return SIZE = 1
//	   
//	   //Here findElement usage will give you class cast exception -- Return Size Blank List
//       System.out.println(eleList.size());
//	   
//	   if(eleList.size() == 1) {
//		   System.out.println("element is present on the page");
//	   }
//	   else
//	   {
//		   System.out.println("element is not present on the page");
//	   }

		if (isElementExist(emailID)) {
			System.out.println("PASS");
		} else {
			System.out.println("FAIL");
		}

		if (isElementExist(forgotpwrdLink, 2)) {
			System.out.println("PASS");
		} else {
			System.out.println("FAIL");
		}

	}

	// This method for one only
	public static boolean isElementExist(By locator) {
		if (driver.findElements(locator).size() == 1) {
			System.out.println("the element : " + locator + " is present on the page one time ");
			return true;
		} else {
			System.out.println("the element : " + locator + " is not present on the page  ");
			return false;
		}

	}

	// Overloaded for multiple elements count
	public static boolean isElementExist(By locator, int ExpectedEleCount) {
		if (driver.findElements(locator).size() == ExpectedEleCount) {
			System.out.println("the element : " + locator + " is present on the page " + ExpectedEleCount + " time ");
			return true;
		} else {
			System.out.println(
					"the element : " + locator + " is not present on the page  " + ExpectedEleCount + " time ");
			return false;
		}

	}

}
