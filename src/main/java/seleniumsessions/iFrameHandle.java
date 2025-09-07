package seleniumsessions;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class iFrameHandle {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.get("https://www.formsite.com/templates/registration-form-templates/vehicle-registration-form/");
		Thread.sleep(2000);

		driver.findElement(By.cssSelector("img[title='Vehicle-Registration-Forms-and-Examples']")).click();
		Thread.sleep(3000);

		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[contains(@id,'frame-one')]")));

		// ASSIGNMENT - FILL COMPLETE FORM
		driver.findElement(By.id("RESULT_TextField-1")).sendKeys("test automations");
		driver.findElement(By.id("RESULT_TextField-3")).sendKeys("USA");
		driver.findElement(By.id("RESULT_TextField-4")).sendKeys("03/04/1997");
		driver.findElement(By.id("RESULT_TextArea-5")).sendKeys("My first frame");
		driver.findElement(By.id("RESULT_FileUpload-6")).sendKeys("C:\\Users\\vyas.abhishek\\Downloads\\sample1.json");
		
		//Contact Information Form : 
		driver.findElement(By.id("RESULT_TextField-8")).sendKeys("Abhishek");
		driver.findElement(By.id("RESULT_TextField-9")).sendKeys("Vyas");
		driver.findElement(By.id("RESULT_TextField-10")).sendKeys("CA 39TH STREET");
		driver.findElement(By.id("RESULT_TextField-11")).sendKeys("Near MC CAFE");
		driver.findElement(By.id("RESULT_TextField-12")).sendKeys("California");
		driver.findElement(By.id("RESULT_RadioButton-13")).sendKeys("California");
		driver.findElement(By.id("RESULT_TextField-14")).sendKeys("75201");
		driver.findElement(By.id("RESULT_TextField-15")).sendKeys("1234567890");
		driver.findElement(By.id("RESULT_TextField-16")).sendKeys("test123@gmail.com");
		driver.findElement(By.id("FSsubmit")).click();
		
		Thread.sleep(4000);
		Alert alert = driver.switchTo().alert();
		driver.findElement(By.xpath("//button[text()='Save")).click();
		Thread.sleep(2000);

		// come to main page after successfully registration 
		driver.switchTo().defaultContent();
		String header = driver.findElement(By.cssSelector("h3.details__form-preview-title")).getText();
		System.out.println(header + " successfully filled ");
		
		
		
		 String header1 = driver.findElement(By.cssSelector("h3.success-text")).getText();
		 System.out.println(header1 + " successfully filled ");
	}

}
