package seleniumsessions;

import java.util.List;

//Screen Pause Trick - elastic search//
//setTimeout(()=>{debugger;},5000)

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SearchOnFlipkart {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException

	{

		driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");

		// driver.manage().window().maximize();

		By searchlocator = By.name("q");
		By suggLocator = By.xpath("//div[@class='YGcVZO _2VHNef']");
		doSearch(searchlocator, "macbook", suggLocator, "pro m4");
	}

	public static void doSearch(By searchlocator, String searchKey, By suggLocator, String suggValue)
			throws InterruptedException

	{

		driver.findElement(searchlocator).sendKeys(searchKey);
		Thread.sleep(4000);

		List<WebElement> sugglist = driver.findElements(suggLocator);
		System.out.println(sugglist.size());
		System.out.println("total number of suggestions : " + sugglist.size());

		for (WebElement e : sugglist) {
			String text = e.getText();
			System.out.println(text);
			if (text.contains(suggValue)) { // getting org.openqa.selenium.ElementClickInterceptedException:Is for GGOGLE
											// Sign-out POP-UP // You may use : driver.manage().window().maximize();
											
				e.click();
				break;
			}
		}
	}

}
