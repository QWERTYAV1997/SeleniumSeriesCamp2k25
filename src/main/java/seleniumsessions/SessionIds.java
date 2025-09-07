package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SessionIds {

	public static void main(String[] args) {
		
		       //1.Open browser
				WebDriver driver = new ChromeDriver(); 
				//sid = 9b603375bc10050dd73eced16f38f505
				
				//2.Enter URL
				driver.get("https://www.google.com");
				
				//3.get title			
				String title = driver.getTitle();
				System.out.println("page|title : " + title);
				
				//4.
				String url = driver.getCurrentUrl();
				System.out.println("page|title : " + title);
				
                //5.
			    //driver.quit();//close browser
				
				//6
				driver.close(); //sid = 123
				//da69ccc5e29117ca240339666747ed34
			   
				//5.1
               //System.out.println(driver.getTitle());
         	   //session ID is getting Null 
			    
			   //driver = new ChromeDriver();     
			    //sid = 2960d086d84fc4d9f54d3289e4d2e923
				
				//6.1
	         	System.out.println(driver.getTitle());
	         	//AFTER CLOSE() :--> NoSuchSessionException: invalid session id
	             //da69ccc5e29117ca240339666747ed34
	              //sid = 2960d086d84fc4d9f54d3289e4d2e923
		

	}

}
