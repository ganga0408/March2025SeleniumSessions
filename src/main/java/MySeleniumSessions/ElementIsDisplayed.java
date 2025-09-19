package MySeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementIsDisplayed {

	static WebDriver driver;

	public static void main(String[] args) {
		
		driver = new ChromeDriver();//browser
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
//		boolean flag = driver.findElement(By.id("input-email")).isDisplayed();
//		System.out.println(flag);
		
//		boolean flag = driver.findElement(By.id("input-email11")).isDisplayed();
//		System.out.println(flag);
		
		By email = By.id("input-email");
		boolean flag = isElementDisplayed(email);
		System.out.println(flag);
		System.out.println(driver.getTitle());
		
		By password = By.name("password11");
		boolean flag1 = isElementDisplayed(password);

	}
	
	public static boolean isElementDisplayed(By locator) {
		try {
			return getElement(locator).isDisplayed();
		} 
		catch (NoSuchElementException e) {
			System.out.println("Element is not displayed on the page:" + locator);
			return false;
		}
		
	}
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

}
