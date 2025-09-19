package MySeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestedIframeHandle {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();//browser
		driver.get("https://selectorshub.com/iframe-scenario/");//page
		
		Thread.sleep(3000);
		
		driver.switchTo().frame("pact1");//f1
		driver.findElement(By.id("inp_val")).sendKeys("selenium");
		
		//Now driver is in f1 & we want to go to current crush which is in f2(frame2).
		driver.switchTo().frame("pact2");//f2
		driver.findElement(By.id("jex")).sendKeys("testing");
		
		//Now driver is in f2 & we want to go to destiny which is in f3.
		driver.switchTo().frame("pact3");
		driver.findElement(By.id("glaf")).sendKeys("automation");
		
		//Now driver is in f3 & we want to enter in the field which is in f2. come back to f2 once again.
		//f2 is parent of f3
		
		//f3 --> f2:
//		driver.switchTo().parentFrame();
//		driver.findElement(By.id("jex")).sendKeys("playwright");//it is not over writing. entering next to previous text
//		//parentframe() is introduced in Se 4.x
//		//parentFrame() --> go to immediate parent. not grand parent.
//		
//		//f2 --> f1:
//		driver.switchTo().parentFrame();
//		driver.findElement(By.id("inp_val")).sendKeys("cypress");
//		
//		//f1 --> page:
//		driver.switchTo().defaultContent();
//		
//		//checking the driver came back to page.
//		String header = driver.findElement(By.tagName("h3")).getText();
//		System.out.println(header);
		
//		//f3 --> f1: can we go directly from f3 to f1?
//		driver.switchTo().frame("pact1");
//		driver.findElement(By.id("inp_val")).sendKeys("naveen");
//		//This is getting error/exception. This is not allowed. Directly we can't go to f1.
//		//Only go like this: f3 --> f2 --> f1
//		//f3 --> f1: not allowed
		
//		//f3 --> f2 : without using parentframe()
//		driver.switchTo().frame("pact2");//f2
//		driver.findElement(By.id("jex")).sendKeys("manual testing");
//		//This is giving exception.
//		//switchTo() --> works only forward direction. It won't work backward direction.
//		//f3 --> f2: not allowed without parentFrame()
		
		//f3 --> f2: default content()
		driver.switchTo().defaultContent();
//		driver.findElement(By.id("glaf")).sendKeys("naveen automation");
		//Error - no such element exception
		
		// where is driver now? f1 or main page?
//		driver.findElement(By.id("inp_val")).sendKeys("naveen automation");
		//Error - no such element exception. Not in f1.
		
		String header = driver.findElement(By.tagName("h3")).getText();
		System.out.println(header);
		//f3 --> defaultcontent() --> goes to main page
		
		//parentframe() is always backward direction.
		
		//page -> f1: switchto.frame1
		//f1 -> f2: switchto.frame2
		//f2 -> f3: switchto.frame3
		//f3 -> f2: switchto.parentframe
		//f2 -> f1: switchto.parentframe
		//f1 -> page: switchto.defaultcontent
		//page -> f3:page -> f1 -> f2 -> f3 step by step
		//f3 -> page: switchto.defaultcontent

	}

}
