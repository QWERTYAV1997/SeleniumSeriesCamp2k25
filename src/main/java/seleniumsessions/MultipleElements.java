package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleElements {

	static WebDriver driver;
	
	public static void main(String[] args) {
		//Fetch total number of links
		//Print each link text on the console
		
		driver = new ChromeDriver();
		driver.get("https://www.amazon.com/");
		
		//Link anchor tag <a>
		
		List<WebElement> Linklist =  driver.findElements(By.tagName("a"));
		int totalLinks = Linklist.size();
		System.out.println("totalLinks available is : "  + totalLinks);
		
		System.out.println("--------------------------------");
        //print text of each link on the console and make sure blank text is not printed here  
		//user for each loop			
//		for (int i =0;i<totalLinks ; i++) {
//			String text = Linklist.get(i).getText();
//			if (text.length()!=0) {
//			System.out.println(text);
//		}	
//	}

		System.out.println("--------------------------------");
		//For each loop 
		for(WebElement e : Linklist) {
			String text = e.getText();
			if(text.length()!=0) {
				System.out.println(text);
			}
		}
		
		//total number of images
		List<WebElement> imgList = driver.findElements(By.tagName("img"));
		int imgcount = imgList.size();
		System.out.println("total number of images : " + imgcount );	
		
}
}