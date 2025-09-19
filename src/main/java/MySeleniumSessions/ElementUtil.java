package MySeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ElementUtil {
	
	private WebDriver driver;
	private Actions act;
	
	public ElementUtil(WebDriver driver) {
		this.driver = driver;
		act = new Actions(driver);		
	}
	
	public void doSendKeys(By locator, String value) {
		if (value == null) {
			throw new ElementException("=== value can not be null ===");
		}
		getElement(locator).sendKeys(value);
	}
	
	public void doMultipleSendKeys(By locator, CharSequence...value) {
		getElement(locator).sendKeys(value);
	}
	
	public void doClick(By locator) {
		getElement(locator).click();
	}
	
	public String doElementGetText(By locator) {
		return getElement(locator).getText();
	}
	
	public boolean isElementDisplayed(By locator) {
		try {
			return getElement(locator).isDisplayed();
		} 
		catch (NoSuchElementException e) {
			System.out.println("Element is not displayed on the page:" + locator);
			return false;
		}
	}
	
	public boolean isElementEnabled(By locator) {
		try {
			return getElement(locator).isEnabled();
		} 
		catch (NoSuchElementException e) {
			System.out.println("Element is not displayed on the page:" + locator);
			return false;
		}
	}
	
	public String getElementDOMAttributeValue(By locator, String attrName) {
		return getElement(locator).getDomAttribute(attrName);
	}
	
	public String getElementDOMPropertyValue(By locator, String propName) {
		return getElement(locator).getDomProperty(propName);
	}
	
	public WebElement getElement(By locator) {
		return driver.findElement(locator);
		
	}
	
	public int getElementsCount(By locator) {
		return getElements(locator).size();
	}
	
	public List<WebElement> getElements(By locator) {
		return driver.findElements(locator);
	}
	
	//**************** Actions Utils ********************//
	
	private void moveToElement(By locator) {
		act.moveToElement(getElement(locator)).perform();
	}
	
	public void menuSubMenuHandlingLevel2(By parentMenu, By childMenu) throws InterruptedException {
		moveToElement(parentMenu);
		Thread.sleep(2000);
		doClick(childMenu);
	}
	
	public void menuSubMenuHandlingLevel3(By menuLevel1, By menuLevel2, By menuLevel3) throws InterruptedException {	
		doClick(menuLevel1);
		Thread.sleep(1000);
		moveToElement(menuLevel2);
		Thread.sleep(1000);
		doClick(menuLevel3);
		
	}
	
	public void menuSubMenuHandlingLevel4(By menuLevel1, By menuLevel2, By menuLevel3, By menuLevel4, String actionType) throws InterruptedException {	
		if(actionType.equalsIgnoreCase("click")) {
			doClick(menuLevel1);
		}
		else if(actionType.equalsIgnoreCase("mousehover")) {
			moveToElement(menuLevel1);
		}
		Thread.sleep(1000);
		moveToElement(menuLevel2);
		Thread.sleep(1000);
		moveToElement(menuLevel3);
		Thread.sleep(1000);
		doClick(menuLevel4);
	}
	
	public void doActionsSendKeys(By locator, String value) {	
		act.sendKeys(getElement(locator), value).perform();
	}
	
	public void doActionsClick(By locator) {
		act.click(getElement(locator)).perform();
	}
	
	public void doActionsSendKeysWithPause(By locator, String value, long pauseTime) {
		if(value == null) {
			throw new RuntimeException("=== Value can not be null ====");
		}
		
		char val[] = value.toCharArray();	
		for (char ch: val) {
			act
				.sendKeys(getElement(locator), String.valueOf(ch))
					.pause(pauseTime)
						.perform();
		}
	}
	
	public void doActionsSendKeysWithPause(By locator, String value) {
		if(value == null) {
			throw new RuntimeException("=== Value can not be null ====");
		}
		
		char val[] = value.toCharArray();	
		for (char ch: val) {
			act.sendKeys(getElement(locator), String.valueOf(ch)).pause(200).perform();
		}
	}
	
	


}
