package seleniumsessions;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class BrowserWindowHandler {

	public static void main(String[] args) throws InterruptedException {
		
		//multiple windows tabs
		//target = _blank :this must be there for opening different windows

		WebDriver driver = new ChromeDriver();
		//PARENT WINDOW
		driver.get("https://www.orangehrm.com/en/contact-sales");
		
		Actions act = new Actions(driver);
		act.sendKeys(Keys.COMMAND).sendKeys(Keys.END).perform();// go to footer
		Thread.sleep(2000);
		
		//CHILD WINDOW
		driver.findElement(By.linkText("OrangeHRM")).click();
		
		//1. Get WindowID set never maintains order and can not maintain duplicate elements
		Set<String> handles = 	driver.getWindowHandles();
		
		//points to just above set
		Iterator<String> it = handles.iterator();
		
		//start with first segment
		String parentWindowId = it.next();
      	System.out.println("parent window id : " + parentWindowId);
		
		String childWindowId = it.next();
		System.out.println("child window id : " + childWindowId);
		
//		parent window id : 07D030D7C5297CE92AA6EEFDFCED745C
//		child window id : 40E0ECE74367FECD61AC2BC396AD16DA
		
		//2. Switching work: 
		
		driver.switchTo().window(childWindowId);
		System.out.println("child window url : "+ driver.getCurrentUrl());
		
		//close the child window 
		driver.close();
		
		//driver is lost now and now again come-back to parent
		driver.switchTo().window(parentWindowId);
		System.out.println("parent window url : " + driver.getCurrentUrl());
		
		driver.findElement(By.id("Form_getForm_FullName")).sendKeys("Abhi");
		
		driver.quit();
	}

}
