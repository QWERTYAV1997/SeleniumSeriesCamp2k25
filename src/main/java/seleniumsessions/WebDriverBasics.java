package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class WebDriverBasics {

	public static void main(String[] args){
		
		//1.Open browser
		WebDriver driver = new EdgeDriver();
		
		//2.Enter URL
		driver.get("https://www.match.com");
		
		//3.get title
		driver.getTitle();
		String title = driver.getTitle();
		System.out.println("page|title : " + title);
		
		//Automation Steps + Validations --> Automation testing
		
		if(title.equals("Match® | The leading dating app for singles. Find better matches.")) {
			System.out.println("title is correct ---- pass");
		}
		else {
			System.out.println("title is not correct ---- fail");
		}

	    driver.quit();//close browser
		
		
		
		

	}

}
