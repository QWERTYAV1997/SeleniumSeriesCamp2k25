package seleniumsessions;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleLanguageLinksCounter {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		
		By langlinks = By.xpath("//div[@id='SIvCob']/a");
		
//		List<WebElement>langlist = driver.findElements(By.xpath("//div[@id='SIvCob']/a"));
//		System.out.println(langlist.size());
		
//	       for(WebElement e : langlist) {
//			String text = e.getText();
//			System.out.println(text);
			
		ElementUtil elUtil = new ElementUtil(driver);
		
		int langlinksCount = elUtil.getElementscount(langlinks);
		System.out.println(langlinksCount);
		
		if(langlinksCount == 9) {
			System.out.println("pass");
		}	
		
		List<String> actuallangText = elUtil.getElementsTextList(langlinks);
		
		if (actuallangText.containsAll(Arrays.asList("हिन्दी","ಕನ್ನಡ","ਪੰਜਾਬੀ"))) {
			System.out.println("All three important elements are present in Right pannel lists");
		}
			
			
		}

	

}
