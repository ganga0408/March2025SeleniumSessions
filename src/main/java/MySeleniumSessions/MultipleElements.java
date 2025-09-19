package MySeleniumSessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleElements {
	
	static WebDriver driver;

	public static void main(String[] args) {
		//fetch total no. of links on the page
		//then print the text of each link on the console.
		//links -- html tag: <a>
		
		driver = new ChromeDriver();
//		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		driver.get("https://www.amazon.in/");
		
		List<WebElement> linksList = driver.findElements(By.tagName("a"));
		
		int totalLinks = linksList.size();//number of size of elements
		System.out.println("total links:" + totalLinks);
		
		//print the text of each link: iterate this list: using for loop
		//index for loop:
		for(int i=0; i<totalLinks; i++) {
			String text = linksList.get(i).getText();
//			System.out.println(text); // blank texts are printed as space/nothing
			//make sure blank text is not printed
			if(text.length()!=0) {
				System.out.println(text);
			}
			
		}
			System.out.println("-------------");
			
			//for each loop:
			for(WebElement e : linksList) {
				String text1 = e.getText();
				if(text1.length()!=0) {
					System.out.println(text1);
				}
			}
			
			//total number of images on the page:
			
			List<WebElement> imgList = driver.findElements(By.tagName("img"));
			
			int imageCount = imgList.size();
			System.out.println("total number of images:" + imageCount);
			
			//
		
		

	}

}
