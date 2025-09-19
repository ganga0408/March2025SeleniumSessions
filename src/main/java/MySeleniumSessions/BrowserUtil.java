package MySeleniumSessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class BrowserUtil {
	
	WebDriver driver;
	
	public WebDriver initDriver(String browserName) {
		
		System.out.println("browser name :" + browserName);
		
		switch (browserName.trim().toLowerCase()) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		case "safari":
			driver = new SafariDriver();
			break;
		default:
			System.out.println("plz pass the right browser:" + browserName);
			throw new BrowserException("===INVALID BROWSER===");
		}
		
		return driver;
	}
	
	//launching url method:
	//url: https://www.google.com
	
	public void launchUrl(String url) {
		System.out.println("application url :" + url);
		if (url == null) {
			throw new BrowserException("===Invalid browser===url cannot be null");
		}
		
		if (url.indexOf("http")!=0) {//it will check both http & https
			throw new BrowserException("===Invalid app url; http(s) is missing===");
		}
		
		driver.get(url);
	}
	
	//Fetch the title method:
	
	public String getPageTitle() {
		return driver.getTitle();			
	}
	
	//Fetch url method:
	
	public String getPageUrl() {
		return driver.getCurrentUrl();
	}
	
	public void closeBrowser() {
		driver.close();
	}
	
	public void quitBrowser() {
		driver.quit();
	}
	

}
