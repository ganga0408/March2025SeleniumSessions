package MySeleniumSessions;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MultipleBrowserHandle {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/contact-sales");// parent window
		
		String parentWindowId = driver.getWindowHandle();//pop -- setting parent window id
		
		Thread.sleep(4000);
		
		Actions act = new Actions(driver);
		act
			.scrollToElement(driver.findElement(By.xpath("//div[@class = 'social-link']/ul")))
				.perform();
		
		WebElement fbEle = driver.findElement(By.xpath("//img[@alt = 'facebook']"));
		WebElement linkEle = driver.findElement(By.xpath("(//img[@alt = 'linkedin'])[1]"));
		WebElement ytEle = driver.findElement(By.xpath("(//img[@alt = 'linkedin'])[2]"));
		
		fbEle.click();
		linkEle.click();
		ytEle.click();
		
		Set<String> handles = driver.getWindowHandles();
		Iterator<String> it = handles.iterator();
		
		//We have to do iterations 4 times means write it.next() 4 times.
		//It is very long method. So we are using while loop 
	
		while(it.hasNext()) {
			String windowId = it.next();
			driver.switchTo().window(windowId);
			System.out.println(driver.getCurrentUrl() + ":" + driver.getTitle());
			
				if (! windowId.equals(parentWindowId)) {
					driver.close();
				}
			Thread.sleep(2000);
		}
		
		driver.switchTo().window(parentWindowId);
		System.out.println(driver.getCurrentUrl() + ":" + driver.getTitle());
		driver.findElement(By.id("Form_getForm_FullName")).sendKeys("test automation");
		driver.quit();

	}

}
