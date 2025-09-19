package MySeleniumSessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverBasics {

	public static void main(String[] args) {
		
		//1. open browser: chrome
		
		WebDriver driver = new ChromeDriver();
		
		//2. enter the url
		
		driver.get("http://www.google.com");
		
		//3. get the page Title
		
		String title = driver.getTitle();
		
		System.out.println("page title:"+ title);
		
		//4. validation, check point: actual vs expected result
		//It is good practice to validate
		
		if(title.equals("Google")) {
			System.out.println("title is correct -- PASS");
		}
		else {
			System.out.println("title is not correct -- FAIL");
		}
		
		
		driver.quit();//close browser
		
		
	}

}
