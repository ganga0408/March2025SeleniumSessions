package Assignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IframesCountOnPage {

	public static void main(String[] args) throws InterruptedException {
		
		//finding how many frames available on the page using Se code:
		WebDriver driver = new ChromeDriver();//browser
		driver.get("https://selectorshub.com/iframe-scenario/");//page
		
		Thread.sleep(3000);
		
		List<WebElement> frames = driver.findElements(By.tagName("iframe"));
		int frameCount = frames.size();
		System.out.println(frameCount);
		
		//How to know frame is there or not in page without opening DOM?
		//right click on page --> view frame source --> reload frame
		//if these options are there then frame is there on the page.

	}

}
