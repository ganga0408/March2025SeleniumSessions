package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import MySeleniumSessions.BrowserUtil;
import MySeleniumSessions.ElementUtil;
import MySeleniumSessions.VerificationUtil;

public class RegistrationFormTest {

	public static void main(String[] args) {
		
		BrowserUtil brUtil = new  BrowserUtil();
		
		WebDriver driver = brUtil.initDriver("chrome");
		brUtil.launchUrl("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		String title = brUtil.getPageTitle();
		System.out.println("Page title :" + title);
		
		VerificationUtil.verifyEquals(title, "Register Account");
		
		ElementUtil eleUtil = new ElementUtil(driver);
		 
		By firstName = By.id("input-firstname");
		By lastName = By.name("lastname");
		By email = By.xpath("//*[@id=\"input-email\"]");
		By telephone = By.cssSelector("#input-telephone");
		By password = By.id("input-password");
		By passwordConfirm = By.xpath("//*[@id=\"input-confirm\"]");
		By checkBox = By.name("agree");
		By submit = By.className("btn-primary");
		By pageHeader = By.tagName("h1");
		
		eleUtil.doSendKeys(firstName, "Bhavani");
		eleUtil.doSendKeys(lastName, "Garikapati");
		eleUtil.doSendKeys(email, "ganga2@zoho.com");
		eleUtil.doSendKeys(telephone, "123456789");
		eleUtil.doSendKeys(password, "abc@123");
		eleUtil.doSendKeys(passwordConfirm, "abc@123");
		eleUtil.doClick(checkBox);
		eleUtil.doClick(submit);
		
		String header = eleUtil.doElementGetText(pageHeader);
		System.out.println("Page Header :" + header);
		
		VerificationUtil.verifyEquals(header, "Your Account Has Been Created!");
		

	}

}
