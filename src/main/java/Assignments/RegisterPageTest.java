package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RegisterPageTest {
	
	static WebDriver driver;

	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		By firstName = By.id("input-firstname");
		By lastName = By.name("lastname");
		By email = By.xpath("//*[@id=\"input-email\"]");
		By telephone = By.cssSelector("#input-telephone");
		By password = By.id("input-password");
		By passwordConfirm = By.xpath("//*[@id=\"input-confirm\"]");
		By checkBox = By.name("agree");
		By submit = By.className("btn-primary");
		By pageHeader = By.tagName("h1");
		
		
		doSendKeys(firstName, "Bhavani");
		doSendKeys(lastName, "Garikapati");
		doSendKeys(email, "ganga1@zoho.com");
		doSendKeys(telephone, "123456789");
		doSendKeys(password, "abc@123");
		doSendKeys(passwordConfirm, "abc@123");
		doClick(checkBox);
		doClick(submit);
		
		String header = doElementGetText(pageHeader);
		System.out.println("Page Header :" + header);
		
		verifyEquals(header, "Your Account Has Been Created!");

	}
	
	public static String doElementGetText(By locator) {
		return getElement(locator).getText();
	}
	
	public static void doClick(By locator) {
		getElement(locator).click();
	}
	
	public static void doSendKeys(By locator, String value) {
		getElement(locator).sendKeys(value);
	}

	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}
	
	public static boolean verifyEquals(String actualValue, String expectedValue) {
		if (actualValue.equals(expectedValue)) {
			System.out.println("actual value :"+ actualValue + " is equal to expected Value :" + expectedValue);
			return true;
		}
		else {
			System.out.println("actual value :"+ actualValue + " is not equal to expected Value :" + expectedValue);
			return false;
		}
	}
}
