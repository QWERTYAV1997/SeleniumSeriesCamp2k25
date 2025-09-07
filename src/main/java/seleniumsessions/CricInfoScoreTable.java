package seleniumsessions;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CricInfoScoreTable {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.get(
				"https://www.espncricinfo.com/series/major-league-cricket-2025-1481991/mi-new-york-vs-washington-freedom-29th-match-1482020/full-scorecard");
		Thread.sleep(4000);

		wicketTakername("Kunwarjeet Singh");

		// xpath : //span[text()='Tajinder
		// Singh']/ancestor::td/following-sibling::td//span/span

		// Batting + balling data
		// span[text()='Tajinder
		// Singh']/ancestor::td/following-sibling::td[contains(@class,'ds-text-right')]

		// Only Batsman : //span[text()='Sharad
		// Lumba']/ancestor::td/following-sibling::td[contains(@class,'ds-text-right')]

		List<String> tajScore = getScorecardList("Tajinder Singh");
		System.out.println(tajScore);

		List<String> sharadScore = getScorecardList("Sharad Lumba");
		System.out.println(sharadScore);
	}

	public static List<String> getScorecardList(String playername) {

		List<WebElement> scorecardlist = driver.findElements(By.xpath(" //span[text()='" + playername
				+ "']/ancestor::td/following-sibling::td[contains(@class,'ds-text-right')]"));

		List<String> scorelist = new ArrayList<String>();

		for (WebElement e : scorecardlist) {
			String text = e.getText();
			if (text.length()!= 0) {
				System.out.println(text);
				scorelist.add(text);
			}
		}
		return scorelist;

	}

	public static String wicketTakername(String batsmanname) {

		String wicketername = driver
				.findElement(
						By.xpath("//span[text()='" + batsmanname + "']/ancestor::td/following-sibling::td//span/span"))
				.getText();

		System.out.println(wicketername);
		return wicketername;

	}

}
