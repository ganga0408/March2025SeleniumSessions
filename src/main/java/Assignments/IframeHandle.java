package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IframeHandle {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();//browser - chrome

		//page
		driver.get("https://www.formsite.com/templates/registration-form-templates/vehicle-registration-form/");//page
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//img[@title='Vehicle-Registration-Forms-and-Examples']")).click();
		Thread.sleep(3000);
		
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[contains(@id, 'frame-one')]")));
		driver.findElement(By.id("RESULT_TextField-1")).sendKeys("automation");
		driver.findElement(By.name("RESULT_TextField-3")).sendKeys("Hyderabad");
		driver.findElement(By.id("RESULT_TextField-4")).sendKeys("08/22/2026");
		driver.findElement(By.xpath("//textarea[@id='RESULT_TextArea-5']")).sendKeys("I want vehicle registration.");
		driver.findElement(By.name("RESULT_FileUpload-6")).sendKeys("C:\\Users\\gpsmu\\OneDrive\\Desktop\\ggg.txt");
		driver.findElement(By.cssSelector("input[name='RESULT_TextField-8']")).sendKeys("Arjun");
		driver.findElement(By.id("RESULT_TextField-9")).sendKeys("Shah");
		driver.findElement(By.name("RESULT_TextField-10")).sendKeys("This Road");
		driver.findElement(By.id("RESULT_TextField-11")).sendKeys("kvr classic");
		driver.findElement(By.id("RESULT_TextField-12")).sendKeys("Hyd");
		driver.findElement(By.id("RESULT_RadioButton-13")).sendKeys("Telangana");
		driver.findElement(By.name("RESULT_TextField-14")).sendKeys("100009");
		driver.findElement(By.name("RESULT_TextField-15")).sendKeys("1234567891");
		driver.findElement(By.id("RESULT_TextField-16")).sendKeys("ggg@open.com");
		driver.findElement(By.className("submit_button")).click();

		String thanksMsg = driver.findElement(By.tagName("h1")).getText();
		String succMsg = driver.findElement(By.tagName("h3")).getText();
		System.out.println(thanksMsg);
		System.out.println(succMsg);
		
		driver.switchTo().defaultContent();
		String header = driver.findElement(By.tagName("h3")).getText();
		System.out.println(header);
		
		

	}

}
