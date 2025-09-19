package MySeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IframeHandle {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();//browser - chrome

		//page
		driver.get("https://www.formsite.com/templates/registration-form-templates/vehicle-registration-form/");//page
		Thread.sleep(3000);
		
		//First we have to click on the image to get iframe web ele.
		driver.findElement(By.cssSelector("img[title = 'Vehicle-Registration-Forms-and-Examples']")).click();
		Thread.sleep(3000);
		
		//switching driver to iframe:
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[contains(@id, 'frame-one')]")));
		driver.findElement(By.id("RESULT_TextField-1")).sendKeys("test automation");
		
//		String header = driver.findElement(By.cssSelector("h3.details__form-preview-title")).getText();
//		System.out.println(header);//no such element exception.
		//Becoz the driver is in the frame. But this web element is in the page. 
		//we have to move driver to the page then this will work. come out of the frame.
		
		//come to main page:
		driver.switchTo().defaultContent();//come out of the frame.
		String header = driver.findElement(By.cssSelector("h3.details__form-preview-title")).getText();
		System.out.println(header);
		
		//Once driver entered the frame, frame part is done then driver have to come out of the frame.

	}

}
