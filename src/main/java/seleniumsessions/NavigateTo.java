package seleniumsessions;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class NavigateTo {

	public class NavgationMethods {

		public static void main(String[] args) throws InterruptedException {
			
			WebDriver driver = new ChromeDriver();
			
			//driver.navigate().to("https://www.google.com"); //google
			//TO--Method is overloaded and get method is not overloaded
			
			try {
				driver.navigate().to(new URL("https://www.google.com"));
			} catch (MalformedURLException e) {//new URL converts to String and than sent to get 
				e.printStackTrace();
			}
			System.out.println(driver.getTitle());
		}	
		
	}
}