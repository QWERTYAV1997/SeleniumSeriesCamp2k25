package seleniumsessions;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MultipleBrowserHandles {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.get("https://www.orangehrm.com/en/contact-sales");
		
		Actions act = new Actions(driver);
		act.sendKeys(Keys.COMMAND).sendKeys(Keys.END).perform();// go to footer
		Thread.sleep(2000);

		String parentWindowID = driver.getWindowHandle();

		Thread.sleep(2000);

		WebElement fbEle = driver.findElement(By.cssSelector("img[alt='facebook logo']"));
		WebElement linkEle = driver.findElement(By.cssSelector("img[alt='linkedin logo']"));
		WebElement utubeEle = driver.findElement(By.cssSelector("img[alt='youtube logo']"));

		fbEle.click();
		linkEle.click();
		utubeEle.click();

		Set<String> handles = driver.getWindowHandles();
		Iterator<String> it = handles.iterator();

		while (it.hasNext()) {
			String windowID = it.next();
			driver.switchTo().window(windowID);
			System.out.println(driver.getCurrentUrl() + ":" + driver.getTitle());

			if (!windowID.equals(parentWindowID)) {
				driver.close();
			}

			Thread.sleep(2000);
		}
		driver.switchTo().window(parentWindowID);
		System.out.println(driver.getCurrentUrl() + " : " + driver.getCurrentUrl());
		driver.findElement(By.id("Form_getForm_FullName")).sendKeys("Abhi");

	}
	
	//Assignment to handles Two windows individually than close than handle again 

}
