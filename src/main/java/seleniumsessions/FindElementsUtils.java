package seleniumsessions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementsUtils {

	static WebDriver driver;
	
	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		By links = By.tagName("a");
		By images = By.tagName("img");
		
		int totallinks = getElementscount(links);
		int totalimages = getElementscount(images);
		
		System.out.println("total links :" +totallinks);
		System.out.println("total images :" + totalimages);
	
		List<String> actualLinkTextlink = getElementsTextList(links);
		for (String e : actualLinkTextlink) {
			System.out.println(e);
		}
		
		if(actualLinkTextlink.contains("Login")) {
			System.out.println("login is present -- pass");
		}
		
		List<String> expectedLists = Arrays.asList("Login" , "Register" , "Brands");
		
		if(actualLinkTextlink.containsAll(expectedLists)) {
			System.out.println("All important links present -- pass");
		}
		
	}
	
	public static List<String> getElementsTextList(By locator) {
		
		List<WebElement> eleList = getElements(locator);
		//Top-casting
		List<String> eletextlist = new ArrayList<String>();//pc=0 , vc=10
		
		for (WebElement e : eleList) {
			String text = e.getText();
			if (text.length()!=0) {
				eletextlist.add(text);
			}		
		}
	return eletextlist;
	}
	
	public static int getElementscount(By locator) {
		return getElements(locator).size();
	}
	
	public static List<WebElement> getElements (By locator) {
		return driver.findElements(locator);
	}

}
