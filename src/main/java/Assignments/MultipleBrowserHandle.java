package Assignments;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MultipleBrowserHandle {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/contact-sales");// parent window
		
		Thread.sleep(4000);
		
		//to scroll to the webElement by using actions class
		Actions act = new Actions(driver);
		act.moveToElement(driver.findElement(By.xpath("//div[@class = 'social-link']/ul"))).perform();
		
		//find the list of images(web elements) 
		List<WebElement> Ele = driver.findElements(By.xpath("//div[@class = 'social-link']/ul//div/img"));
		int Elecount = Ele.size();
		System.out.println(Elecount);
		
		//iterating each webelement one by one opening seperately. not all at a time.
		for(WebElement e: Ele) {
			e.click();
			Set<String> handles = driver.getWindowHandles();
			Iterator<String> it = handles.iterator();
			String parentWindowId = it.next();
			String childWindowId = it.next();
			driver.switchTo().window(childWindowId);
			System.out.println(driver.getCurrentUrl() + " : " + driver.getTitle());
				if(!childWindowId.equals(parentWindowId)) {
					driver.close();
			}
			Thread.sleep(2000);
			driver.switchTo().window(parentWindowId);
		}
		
		System.out.println(driver.getCurrentUrl() + ":" + driver.getTitle());
		driver.findElement(By.id("Form_getForm_FullName")).sendKeys("test automation");
		driver.quit();
		

	}

}
