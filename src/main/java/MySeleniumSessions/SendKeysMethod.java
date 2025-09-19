package MySeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SendKeysMethod {

	static WebDriver driver;

	public static void main(String[] args) {
		
		driver = new ChromeDriver();//browser
//		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
//		String emailId = "naveen@gmail.com";
//		StringBuilder emailIdBuilder = new StringBuilder("tom@gmail.com");
//		StringBuffer emailIdBuffer = new StringBuffer("test@gmail.com");
//		
//		driver.findElement(By.id("input-email")).sendKeys(emailId);
//		driver.findElement(By.id("input-email")).sendKeys(emailIdBuilder);
//		driver.findElement(By.id("input-email")).sendKeys(emailIdBuffer);
//		
//		driver.findElement(By.id("input-email")).sendKeys(emailId, emailIdBuilder, emailIdBuffer);
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		String initialName = "Naveen";
		String middleName = "Automation";
		String lastName = "Labs";
		
//		driver.findElement(By.id("input-firstname")).sendKeys(initialName, middleName, lastName);
		
		driver.findElement(By.id("input-firstname")).sendKeys(initialName," ", middleName," ", lastName);
		
		
//		driver.findElement(By.id("input-firstname")).sendKeys(null);  
		//IllegalArgumentException: Keys to send should not be null.
		//null is not allowed.
		
		By lastname = By.id("input-lastname");
		
		ElementUtil eleUtil = new ElementUtil(driver);
		eleUtil.doSendKeys(lastname, "testing");
		
		//sendKeys:
		//single value - allowed
		//multiple values - allowed
		//String, StringBuilder, StringBuffer - allowed
		//null - not allowed

	}

}
