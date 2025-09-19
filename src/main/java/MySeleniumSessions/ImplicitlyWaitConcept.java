package MySeleniumSessions;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitlyWaitConcept {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		//How to write ImplicitlyWait?
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));//Sel 4.x -- latest syntax
		//driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);//Sel 3.x -- old syntax
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		//ImplicitlyWait --> method
		//1. global wait --> once its applied, it will be there throughout the session.
		//it will be applicable for all the web elements.
		//and its applicable only for web elements.
		//not applicable for non web elements: title, url, alerts, windows.

	}

}
 