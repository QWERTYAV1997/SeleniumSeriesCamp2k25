package seleniumsessions;

public class WaitsConcepts {

	public static void main(String[] args) throws InterruptedException {

		// waits concept is sync between app and script
		Thread.sleep(10000); // applied for 10s but scripts executed in 2s so there is a 8s loss
		Thread.sleep(10000); // applied for 10s but scripts executed in 15s so there is a 5s gain

		// Hence waits will improve the loss and gain in the script

		// Types :
		// 1. Implicit wait
		// 2. Explicit wait : a.WebDriver wait ,,,,  b.Fluent wait
		
		//wait cancel those extra 8s but not add additional 5s gain runs dynamically 
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
