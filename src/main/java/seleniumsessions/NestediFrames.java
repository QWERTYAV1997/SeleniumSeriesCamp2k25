package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestediFrames {

static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.get("https://selectorshub.com/iframe-scenario/");
		Thread.sleep(2000);
		
		int framecount = driver.findElements(By.tagName("iframe")).size();
		System.out.println(framecount);

		driver.switchTo().frame("pact1"); //f1   
		driver.findElement(By.id("inp_val")).sendKeys("selenium");
		
		driver.switchTo().frame("pact2"); //f2
		driver.findElement(By.id("jex")).sendKeys("testing");
		
		driver.switchTo().frame("pact3"); //f3
		driver.findElement(By.id("glaf")).sendKeys("automation");
		
//		//move f3 to f2
//		driver.switchTo().parentFrame();
//		driver.findElement(By.id("jex")).sendKeys(" playwright");
//		
//		//move f2 to f1
//		driver.switchTo().parentFrame();
//		driver.findElement(By.id("inp_val")).sendKeys(" grid");
//		
//		//come back to main page
//		driver.switchTo().defaultContent();
//		String header = driver.findElement(By.tagName("h3")).getText();
//		System.out.println(header);
		
		//f3 to f1 directly - directly to grandparent from f3 to f1 is not allowed 
//		driver.switchTo().frame("pact1");
//		driver.findElement(By.id("inp_val")).sendKeys("naveen");
		
		//f3 to f2: no parent frame used
//		driver.switchTo().frame("pact2"); //f2 --switch to .frame always works in forward direction
//		driver.findElement(By.id("jex")).sendKeys("manual testing");
		
		//f3 to f2 : using default content : not working may be driver on f1
//		driver.switchTo().defaultContent();  
//		driver.findElement(By.id("inp_val")).sendKeys("seluiom");
		
		//f3 : default content goes to main page 		
//		driver.switchTo().defaultContent();  
//		String header = driver.findElement(By.tagName("h3")).getText();
// 		System.out.println(header);
		
		//page -->f1:switchto.frame1
 		//f1-->f2 : switchto.frame2
 		//f2-->f3 : switchto.frame3
 		//f3-->f2 : switchto.parentframe
 		//f2-->f1 : switchto.parentframe
		//f1-->Page : switch.DC
 		//page -->f3 : page-->f1--f2--f3
 		//f3>>DC to move to main page
 		
 	
		
		
	}

}
