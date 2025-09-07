package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AuthenticationPopup {

	public static void main(String[] args) {
	
		//4.Authentication Pop-up  :Not a javascript pop-up
		
		WebDriver driver = new ChromeDriver();
		
		String username = "admin";
		String password = "admin";
		driver.get("https://"+username+":"+password+"@"+"the-internet.herokuapp.com/basic_auth");
		//hack to deal with such popups enter creds in link itself
		
		//Solution : Selenium 4X mein discuss hoga aage
		
		
		
		
		
		

	}

}
