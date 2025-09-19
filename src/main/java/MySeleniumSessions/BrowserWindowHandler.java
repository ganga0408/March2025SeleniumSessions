package MySeleniumSessions;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class BrowserWindowHandler {

	public static void main(String[] args) throws InterruptedException {
		
		//multiple windows/tabs
		//in html if target=_blank, then it always open in the new window/tab.
		//WindowHandler will always use when we open a link if it opens in a new window/tab then we will handle that with windowHandler.
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/contact-sales");//parent window
		
		Thread.sleep(4000);
//		driver.findElement(By.linkText("About Us")).click();
		// if we write above line we have to scroll down to that particular element is showing. otherwise we will get exception.
		//So to avoid that we are using actions class.
		
		Actions act = new Actions(driver);
		act.moveToElement(driver.findElement(By.linkText("About Us"))).click().perform();
		
		
		//to switch between one window to other window we want WindowID.
		//How to get WindowId? --> By using getWindowHandles();
		
		//1. get the window Ids:
		
		Set<String> handles = driver.getWindowHandles();
		
		//Set never maintains index.
		//Set is a collection. It does not maintain duplicate elements. It doesn't maintain index. Only maintains unique values.
		//So to iterate the Set we use Iterator();
		
		Iterator<String> it = handles.iterator();
		//Iterator points to just above the first segment.Then at that place value is not there.
		
		String parentWindowId = it.next();
		System.out.println("parent window id :" + parentWindowId);
		
		String childWindowId = it.next();
		System.out.println("child window id :" + childWindowId);
		
		//Window Id's are always unique. That's why we always have to fetch these dynamically.
		
		//2.Switching work:
		driver.switchTo().window(childWindowId);
		System.out.println("child window title:" + driver.getTitle());
		System.out.println("child window url:" + driver.getCurrentUrl());
		
		//3.close the child window:
		driver.close();
		
		//Now driver is lost.
		//come back to parent window:
		driver.switchTo().window(parentWindowId);
		System.out.println("parent window title:" + driver.getTitle());
		System.out.println("parent window url:" + driver.getCurrentUrl());
		
		driver.findElement(By.id("Form_getForm_FullName")).sendKeys("test automation");
		driver.quit();
		
		//When we open a window in some sites it shows accept/delete cookies. This is not a popup.
		//So find driver.findElement and close/accept the cookies.
		//Don't need to do any kind of switch.
		//These all are part of main page.
		
		//When a random adv popup is coming, we don't know exact time when it is coming. How to handle?
		//For random popups behaviour we can't handle those.Its getting triggered automatically. 
		//We don't know how it is coming. Such type we can't handle.
		//If we know fixed behaviour popups, then we can handle those.
		
		
	}

}
