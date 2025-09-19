package MySeleniumSessions;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptPopUpAlertHandle {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		
//		driver.switchTo().alert();//without popup alert & switching to alert then we will get NoAlertPrecentException - no such alert
		
		//js popup: alert, prompt, confirm
		//Alert API: to handle all these 3 pop ups in Se
		//This method only will work of JS pop ups. Not for advertising pop ups.
		//These are not web elements.
		
//		//1.alert:
		driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
		Thread.sleep(4000);
		
		Alert alert = driver.switchTo().alert();//driver moves to alert pop up.
		//Alert is an Interface.
		//alert() returns Alert
		String text = alert.getText();
		System.out.println(text);
		
		alert.accept();//click on OK button
//		alert.dismiss();//cancel the alert
		
//		//2.confirm:
//		driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
//		Thread.sleep(4000);
//		
//		Alert alert = driver.switchTo().alert();
//		String text = alert.getText();
//		System.out.println(text);
//		
////		alert.accept();//click on OK
//		alert.dismiss();//click on cancel
		
		//3.prompt:
		//We will never see 2 text fields on alert. only 1 text field will be there.
//		driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
//		Thread.sleep(4000);
//		
//		Alert alert = driver.switchTo().alert();
//		String text = alert.getText();
//		System.out.println(text);
//		
//		//alert.sendKeys("naveen automation");//sendKeys() is used to write in the text field in pop up
//		alert.sendKeys("selenium testing");
//		Thread.sleep(4000);
//		
//		alert.accept();//click on OK
//		alert.dismiss();//click on cancel

	}

}
