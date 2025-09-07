package seleniumsessions;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTableConcept {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.get("https://selectorshub.com/xpath-practice-page/");
		Thread.sleep(4000);

		// a[text()='Joe.Root']/parent::td/preceding-sibling::td/input[@type='checkbox']
		// driver.findElement(By.xpath("//a[text()='Joe.Root']/parent::td/preceding-sibling::td/input[@type='checkbox']")).click();

		selectUser("Joe.Root");
		selectUser("John.Smith");
		List<String> joeinfo = getUserInfoList("Joe.Root");
		System.out.println(joeinfo);
		List<String> johninfo = getUserInfoList("John.Smith");
		System.out.println(johninfo);

		// a[text()='Joe.Root']/parent::td/following-sibling::td

	}

	public static List<String> getUserInfoList(String username) {
		List<WebElement> userInfoLists = driver
				.findElements(By.xpath("//a[text()='Joe.Root']/parent::td/following-sibling::td"));

		System.out.println(userInfoLists.size());

		List<String> InfoList = new ArrayList<String>();

		for (WebElement e : userInfoLists) {
			String text = e.getText();
			System.out.println(text);
			InfoList.add(text);
		}

		return InfoList;
	}

	public static void selectUser(String username) {
		driver.findElement(
				By.xpath("//a[text()='" + username + "']/parent::td/preceding-sibling::td/input[@type='checkbox']"))
				.click();

	}

}
