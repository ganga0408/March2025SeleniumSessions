package MySeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameHandle {

	public static void main(String[] args) throws InterruptedException {
		
		//frame is also a webElement & it has Html DOM.
		//driver is in the page not in the frame.
		//iframe is also html DOM.
		//we have to switch driver to iframe to interact within their elements.
		//we have to come out of the frame to interact with page elements.
		//How to come out from frame?
		//switchTo().defaultContent.
		
		WebDriver driver = new ChromeDriver();//browser

		driver.get("http://www.londonfreelance.org/courses/frames/index.html");//page
		Thread.sleep(2000);
//		String header = driver.findElement(By.tagName("h2")).getText();
//		System.out.println(header); //Error is coming. why?
		//Becoz tagname is not in page. It is in frame. 
		//We can't handle web ele in frame directly. we have to move driver into frame & then interact with web ele.
		
//		driver.switchTo().frame(2);//index based.In DOM it is 3rd frame. in index version: 2
		//index of ele can change at any time. so we can't trust this method.
		
//		driver.switchTo().frame("main");//name based.
		//If name or id not available then there is one more overload method with web Element.
		
		driver.switchTo().frame(driver.findElement(By.xpath("//frame[@src = 'top.html']")));
		
		String header = driver.findElement(By.tagName("h2")).getText();
		System.out.println(header);
		
		//Why frame/ iframe is there?
		//To provide data/element security frame or iframe is provided.
		//It is not easy to hack.

	}

}
