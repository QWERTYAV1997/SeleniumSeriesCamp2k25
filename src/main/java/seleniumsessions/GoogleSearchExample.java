package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleSearchExample {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.get("https://www.google.com/");

		By searchlocator = By.name("q");
		By suggLocator = By.xpath("//ul[@class='G43f7e']//li//div[@class='wM6W7d']/span");
		doSearch(searchlocator, "Selenium Automation ", suggLocator, "tutorial");
	}

	public static void doSearch(By searchlocator, String searchKey, By suggLocator, String suggValue)
			throws InterruptedException {

		driver.findElement(searchlocator).sendKeys(searchKey);
		Thread.sleep(4000);

		List<WebElement> sugglist = driver.findElements(suggLocator);
		System.out.println(sugglist.size());
		System.out.println("total number of suggestions : " + sugglist.size());

		for (WebElement e : sugglist) {
			String text = e.getText();
			System.out.println(text);
			if (text.contains(suggValue)) {// getting org.openqa.selenium.ElementClickInterceptedException:
				e.click();
				break;
			}
		}
	}
}
