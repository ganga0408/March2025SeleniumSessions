package MySeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class ActionsDragAndDrop {
	
	static WebDriver driver;

	public static void main(String[] args) {
		
		//Web Element to Web Element only (not from c drive to d drive)
		
		driver = new ChromeDriver();
		driver.get("https://jqueryui.com/resources/demos/droppable/default.html");
		
		WebElement sourceEle = driver.findElement(By.id("draggable"));
		WebElement targetEle = driver.findElement(By.id("droppable"));
		
		Actions act = new Actions(driver);
		
//		act
//			.clickAndHold(sourceEle)
//				.moveToElement(targetEle)
//					.release()
//						.build()
//							.perform();
		
//		Action action = act
//							.clickAndHold(sourceEle)
//								.moveToElement(targetEle)
//									.release()
//										.build();
//		
//		action.perform();
		
		//Action is an Interface - return type of build: Action (I) -- creating all the composite actions, but not performing anything on the page.
		//Actions is a class - return type of perform: void -- performs all the composite actions on the page.
		// this is the perfect example of builder pattern.
		//A1,A2,A3....An.B.P:valid
		//A1,A2,A3...An.P:Valid
		//A1,A2,...An.B:not valid-but I can store in some Action ref variable and then perform it.
		//A1,A2...An:not valid
		//A1,A2..An ---Actions, B-Build, P-Perform
		
		act.dragAndDrop(sourceEle, targetEle).perform();
		
	
	}

}
