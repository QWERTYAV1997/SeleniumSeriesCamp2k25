package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploadPopup {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://practice.expandtesting.com/upload");

		//input // type = file must be there for any file upload options 
		driver.findElement(By.id("fileInput")).sendKeys("C:\\Users\\vyas.abhishek\\Downloads\\sample1.json");
		
		
		//if Type = file not there than ask dev to add it otherwise we can't not automate
		//1. than we should use third party libraries
		//1.sikuliLibrary - old deprecated
		//Auto-It - works only for windows only
		//Robot class - works only for windows 
		
		
		
	}

}
