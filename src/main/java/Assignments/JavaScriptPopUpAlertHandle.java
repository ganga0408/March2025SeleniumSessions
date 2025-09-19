package Assignments;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptPopUpAlertHandle {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		
		//1. without entering user name and password:
//		driver.findElement(By.xpath("//button[@class = 'signin-btn']")).click();
//		
//		Alert alert = driver.switchTo().alert();
//		String text = alert.getText();
//		System.out.println(text);
//		
//		if(text.contains("user name")) {
//			System.out.println("alert message pop up is correct.");
//		}
//		
//		alert.accept();
		
		//2. without entering only password:
//		
//		driver.findElement(By.xpath("//input[@class = 'email-input']")).sendKeys("ggg");
//		driver.findElement(By.xpath("//button[@class = 'signin-btn']")).click();
//		
//		Alert alert = driver.switchTo().alert();
//		String text = alert.getText();
//		System.out.println(text);
//		
//		if(text.contains("password")) {
//			System.out.println("alert message pop up is correct.");
//		}
//		
//		alert.accept();
		
		//3.  entering both user name and  password:
		
				driver.findElement(By.xpath("//input[@class = 'email-input']")).sendKeys("ggg");
				driver.findElement(By.xpath("//input[@class = 'form-control']")).sendKeys("ggg@123");
				
				driver.findElement(By.xpath("//button[@class = 'signin-btn']")).click();
				
				String text = driver.findElement(By.xpath("//p[@class = 'sub-head-label-bold']")).getText();
				
				System.out.println(text);
				
				if(text.contains("human")) {
					System.out.println("You are succefully signed in");
				}
				
				
	

	}

}
