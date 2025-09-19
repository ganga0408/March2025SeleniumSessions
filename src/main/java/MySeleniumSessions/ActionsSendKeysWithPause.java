package MySeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsSendKeysWithPause {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
//		WebElement firstName = driver.findElement(By.id("input-firstname"));
		
//		Actions act = new  Actions(driver);
		
//		String name = "Naveen Automation Labs";
//		act.sendKeys(firstName, name).perform();
//		char value[] = name.toCharArray();//We are converting name to char Array.becoz we want to print that name char by char.
//		
//		for(char ch: value) {
//			act
//				.sendKeys(firstName, String.valueOf(ch)) // we never/can't enter ch directly in any sendKeys(). So we have to convert into String by using String.valueOf(). Never use toString(). 
//					.pause(500)
//						.perform();
//		}
		
		//SendKeys() only allows String, StringBuffer, StringBuilder as values.
		//Thread and pause both are same. Pause is a wrapper of thread.
		
		
		By firstName = By.id("input-firstname");
		doActionsSendKeysWithPause(firstName, "Welcome to naveen automation labs", 200);
	
	}
	
	public static void doActionsSendKeysWithPause(By locator, String value, long pauseTime) {
		Actions act = new Actions(driver);
		char val[] = value.toCharArray();
		
		for (char ch: val) {
			act
				.sendKeys(getElement(locator), String.valueOf(ch))
					.pause(pauseTime)
						.perform();
		}
	}
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

}
