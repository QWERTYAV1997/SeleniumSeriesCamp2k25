package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SVGElementsConcepts {

	public static void main(String[] args) throws InterruptedException {

		// SVG Elements SVG elements are the building blocks of SVG (Scalable Vector
		// Graphics) images.
		// They define shapes, text, images, and other graphical elements that can be
		// displayed on the web.
		// These elements can be styled with CSS and manipulated with JavaScript.
		// normal xpath wont work in case of SVG

		// SVG SPECIAL XPATH :
		// (//*[local-name()='svg' and @fill='none'])[1]

		WebDriver driver = new ChromeDriver();
//		driver.get("https://www.flipkart.com/");
//		Thread.sleep(2000);
//		driver.findElement(By.name("q")).sendKeys("macbook");
//		driver.findElement(By.xpath("(//*[local-name()='svg' and @fill='none'])[1]")).click();

		// SVG GRAPH HANDLE

		driver.get("https://petdiseasealerts.org/forecast-map/#/");
		Thread.sleep(6000);

		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[contains(@id,'map-instance')]")));
		String svgxpath = "//*[local-name()='svg' and @id='map-svg']//*[name()='g' and @id='regions']//*[name()='path']";
		List<WebElement> statesList = driver.findElements(By.xpath(svgxpath));
		System.out.println(statesList.size());// 51
		
		Actions act = new Actions(driver);

		for (WebElement e : statesList) {
			act.moveToElement(e).pause(500).perform();
			String statename = e.getAttribute("name");
			System.out.println(statename);
			
			if(statename.contains("Maryland")) {
				e.click();
				break;
			}
			
			//Assignment : total no. of driver elements to capture on hover over graphs to practice SVG 
			//check emi calculator video from naveen youtube channel 
			
		}

	}

}
