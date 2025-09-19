package MySeleniumSessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HeadLessAndIncognitoMode {

	public static void main(String[] args) {
		
		//headless: no browser is launched.
		//testing is happening behind the scene.
		//advantages:
		//1. speed
		//2. useful in CICD pipeline - linux machine/docker
		//for docker/linux machine there is no UI then where will we run the test cases? In headless mode.
		
		//Incognito -- means private window.
		//Can we use headless & Incognito together?
		//yes, we can.
		
		//ChromeOptions is only for chrome.
		ChromeOptions co = new ChromeOptions();//for headless mode to run test cases we use chromeoptions
		
		co.addArguments("--headless");
		co.addArguments("--incognito");
		
		WebDriver driver = new ChromeDriver(co);//browser is not opening.
		
		//for firefox:
//		FirefoxOptions fo = new FirefoxOptions();
////		fo.addArguments("--headless");
//		fo.addArguments("--incognito");
//			
//			WebDriver driver = new FirefoxDriver(fo);
		
		//for Edge browser:
//		EdgeOptions eo =new EdgeOptions();
//		eo.addArguments("--headless");
//		
//		Edge -- open in the incognito mode -- find out the switch for edge: inPrivate.
//		WebDriver driver = new EdgeDriver(eo);
		
		//safari? -- doesn't support headless mode.
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");	
		
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		
		driver.quit();
		

	}

}
