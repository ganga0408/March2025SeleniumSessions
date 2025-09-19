package MySeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploadPopUp {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://practice.expandtesting.com/upload");
		
		//in html type=file should be there. Then only we can automate this. This is not direct solution. This is also a hack.
		//if type= file is not there. Then we can't automate this.
		//Don't click(). If we click(), then it is blocked.
		
//		driver.findElement(By.id("fileInput")).sendKeys("C:\\Users\\gpsmu\\OneDrive\\Desktop\\New Text Document.txt");
		driver.findElement(By.id("fileInput")).sendKeys("C:\\Users\\gpsmu\\OneDrive\\Desktop\\b2d77f44-99b2-.jpg");
		
		//if type=file is not there?
		//ask your dev team to add type = file.
		//otherwise we can not automate this use case.
		//we can use some 3rd party libs:not at all recommended.
		//1.Sikuli : very old lib (depricated)
		//2.AutoIt - 3rd open source -- works only for windows OS -- never use it.
		//3.Robot class - works only for windows OS.

	}

}
