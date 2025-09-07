package seleniumsessions;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchRightPanelLinks {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

//		By rightPanelLinks = By.className("list-group-item");
//		
//		List<WebElement> rightpanellinkslists =driver.findElements(rightPanelLinks);
//		System.out.println(rightpanellinkslists.size());
//		
//		for (WebElement e : rightpanellinkslists) {
//			String text = e.getText();
//			System.out.println(text);
//		}
//		
		ElementUtil elUtil = new ElementUtil(driver);
//		
//		int actuallinksCount = elUtil.getElementscount(rightPanelLinks);
//		System.out.println(actuallinksCount);
//		
//		if(actuallinksCount == 13) {
//			System.out.println("pass");
//		}	
//		
//		List<String> actuallistText = elUtil.getElementsTextList(rightPanelLinks);
//		
//		if (actuallistText.containsAll(Arrays.asList("Login" , "Register" , "Brands"))) {
//			System.out.println("All three important elements are present in Right pannel lists");
//		}
//		
		// DO ASSIGNMENT OF FOOTERS ON PAGES

		By footerPanelLinks = By.xpath("//footer//a");

		List<WebElement> footerpanellinkslists = driver.findElements(footerPanelLinks);
		System.out.println(footerpanellinkslists.size());

		for (WebElement e : footerpanellinkslists) {
			String text = e.getText();
			System.out.println(text);

		}

		int footerlinksCount = elUtil.getElementscount(footerPanelLinks);
		System.out.println(footerlinksCount);

	}

}
