package seleniumsessions;

import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class TopCastingOptions {

	public static void main(String[] args) {

     //1.CD d = new CD 
	 //valid but not recommended
	 //can not be used for cross browser
//	 ChromeDriver driver = new ChromeDriver();
//	 EdgeDriver driver1 = new EdgeDriver();

	 //2.WD d = new CD
	 //Local testing
	 //valid and recommended for cross browser testing
	 WebDriver driver2 = new ChromeDriver(); //Webdriver is an Interface
	 driver2 = new  ChromeDriver();
	 driver2 = new  EdgeDriver();
	 
	 //3.WD d = new RWD(address , capabilities)
	 //used for running test on Selenium grid , remote server , AWS Cloud
	 //WebDriver driver3 = new RemoteWebDriver( remoteAddress , capabilities);	 
	 
		//4. SC d = new CD();
		//valid but not recommended
       //SearchContext driver4 = new ChromeDriver();
 
	  //5.RWD d  = new CD();
	  //valid and recommended but not support remote execution
      // RemoteWebDriver driver  = new ChromeDriver();
	
	 //6.ChD d = new CD() ;
	//valid but not recommended 
	 //used only for chrome and firefox driver
    //ChromiumDriver driver = new ChromeDriver();
    //driver = new  EdgeDriver();
	 
	   //7.SC d = new RWD();
	//valid but not recommended 
	 //SearchContext driver4 = new RemoteWebDriver( remoteAddress , capabilities);	 
	 
	 
	 
	 
	 
	}

}
