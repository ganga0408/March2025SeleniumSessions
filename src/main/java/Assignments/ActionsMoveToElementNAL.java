package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsMoveToElementNAL {
	
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		By parentMenu = By.xpath("//a[text() = 'Desktops']");
		By childMenu = By.xpath("//a[text() = 'PC (0)']");
		
		menuSubMenuHandlingLevel2(parentMenu, childMenu);

	}
	
	public static void menuSubMenuHandlingLevel2(By parentMenu, By childMenu) throws InterruptedException {
		Actions act = new Actions(driver);
		act.moveToElement(getElement(parentMenu)).perform();
		Thread.sleep(2000);
		driver.findElement(childMenu).click();
	}
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

}
