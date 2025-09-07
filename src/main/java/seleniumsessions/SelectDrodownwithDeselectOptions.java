package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDrodownwithDeselectOptions {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://html.com/attributes/select-multiple/");

		Select select = new Select(driver.findElement(By.xpath("//Select[@multiple]")));

		boolean isMultiple = select.isMultiple();
		System.out.println(isMultiple);

		if (select.isMultiple()) {
			select.selectByVisibleText("American flamingo");
			select.selectByVisibleText("Chilean flamingo");
			select.selectByVisibleText("Greater flamingo");
		}
		
		Thread.sleep(4000);
		select.deselectByVisibleText("Chilean flamingo");
		Thread.sleep(4000);
		select.deselectAll();
	}

}
