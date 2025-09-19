package MySeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetTextFieldValue {

	static WebDriver driver;

	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");	
		
//		driver.findElement(By.id("input-email")).sendKeys("naveen@gmail.com");
		
//		String text = driver.findElement(By.id("input-email")).getText();
//		System.out.println(text);//blank -- this is not correct.
		
//		String text = driver.findElement(By.id("input-email")).getDomAttribute("value");
//		System.out.println(text);//blank -- this is also not working.
		
//		String text = driver.findElement(By.id("input-email")).getDomProperty("value");
//		System.out.println(text);
//		
		//Whenever we are entering the value in a text field and want to fetch or get that value through code. Use getDomProperty()
		
		By emailId = By.id("input-email");
		
		getElement(emailId).sendKeys("naveen@gmailcom");
		String text = getElementDOMPropertyValue(emailId, "value");
		System.out.println(text);
		
		String placeholderVal = getElementDOMAttributeValue(emailId, "placeholder");
		System.out.println(placeholderVal);
		
	}
	public static String getElementDOMAttributeValue(By locator, String attrName) {
		return getElement(locator).getDomAttribute(attrName);
	}
	
	public static String getElementDOMPropertyValue(By locator, String propName) {
		return getElement(locator).getDomProperty(propName);
	}
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

}
