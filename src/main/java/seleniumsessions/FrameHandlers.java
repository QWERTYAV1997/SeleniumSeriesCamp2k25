package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameHandlers {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.get("https://www.londonfreelance.org/courses/frames/index.html");
		Thread.sleep(2000);
		
		driver.switchTo().frame(2);
		driver.switchTo().frame("main");
		driver.switchTo().frame(driver.findElement(By.xpath("//frame[@src='top.html']")));
				
		String header = driver.findElement(By.tagName("h2")).getText();
		System.out.println(header);
		
		driver.findElement(By.cssSelector("img[title='Vehicle-Registration-Forms-and-Examples']"));
		Thread.sleep(3000);
		
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[contains(@id,'frame-one')]")));
        driver.findElement(By.id("RESULT_TextField-1")).sendKeys("test automations");
		
		
		
		
		
	}

}
