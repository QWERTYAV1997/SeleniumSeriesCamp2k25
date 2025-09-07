package seleniumsessions;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptPopupHandle {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		//driver.switchTo().alert();
		// js : pop-up , alert , prompt , confirm
		// Alert API

		// 1.alert : having just OK button 
//		driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
//		Thread.sleep(4000);
//		Alert alert = driver.switchTo().alert();	
//		String text = alert.getText();
//		System.out.println(text);
//		alert.accept();

		// 2.confirm: having OK or Cancel button 
//		driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
//		Thread.sleep(4000);
//		Alert alert = driver.switchTo().alert();
//		String text = alert.getText();
//		//alert.accept();
//		alert.dismiss();

		// 3.prompt : user has to input
		driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
		Thread.sleep(4000);
		Alert alert = driver.switchTo().alert();
		String text = alert.getText();
		System.out.println(text);
		alert.sendKeys("naveen");
		alert.accept();
		//alert.dismiss();  //If both are together than gives: NoAlertPresentException
		//Rediff-Popup-Assignment
		
//		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
//		driver.findElement(By.xpath("//input[@class='email-input']")).sendKeys("test@gmail.com");
//		driver.findElement(By.xpath("//button[text()='Log In']")).click();
//		Thread.sleep(4000);
//		Alert alert = driver.switchTo().alert();
//		String text = alert.getText();
//		System.out.println(text);
//		alert.accept();
		
	
		
		
		
		
	
		
		
		
		
		
		
		
		

	}

}
