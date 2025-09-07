package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class ActionsDragandDrop {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.get("https://jqueryui.com/resources/demos/droppable/default.html");

		// 3 - Actions : click+hold , move , drop
		// webelement to webelement

		WebElement sourceEle = driver.findElement(By.id("draggable"));
		WebElement targetEle = driver.findElement(By.id("droppable"));

		Actions act = new Actions(driver);
//		Action action  = act
//				  .clickAndHold(sourceEle) 
//				     .moveToElement(targetEle) 
//				        .release()
//				            .build();

		// action.perform();

		// return type of build : Action(I) --creating all composite actions but not
		// performing anything on the page.
		// return type of perform : void -- performs all the composite actions on the
		// page.
		// Action1.A2.......B.P : Valid
		// .B -- Not valid
		// A1.A2..act.build().: Not valid but can store in some action and perform it
		// A1.A2....NOT VALID

		// or
		act.dragAndDrop(sourceEle, targetEle).perform();

		// Assignment to print menu and sub-menu -
		// sub-sub-menu on console write 3 nested For loops
	}

}
