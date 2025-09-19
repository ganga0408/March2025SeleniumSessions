package Assignments;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsMoveToElementLevel4BigBasket {
	
	static WebDriver driver;
	

	public static void main(String[] args) throws InterruptedException {
		
		driver = new ChromeDriver();
		driver.get("https://www.bigbasket.com/");
		
		Actions act = new Actions(driver);
		
		driver.findElement(By.xpath("(//span[text()='Shop by'])[2]")).click();
		Thread.sleep(1000);
		List<WebElement> menuLevel1List = driver.findElements(By.xpath("(//div[@class='CategoryMenu___StyledMenuItems-sc-d3svbp-4 fpskRu']/nav/ul)[1]/li"));
		int level1List = menuLevel1List.size();
		System.out.println("Total no. of links in Sub-Category: "+ menuLevel1List.size());
		
		//List<WebElement> menuLevel2List = driver.findElements(By.xpath("(//div[@class='CategoryMenu___StyledMenuItems-sc-d3svbp-4 fpskRu']/nav/ul)[2]/li"));
		//List<WebElement> menuLevel3List = driver.findElements(By.xpath("(//div[@class='CategoryMenu___StyledMenuItems-sc-d3svbp-4 fpskRu']/nav/ul)[3]/li"));
		
		
		
	//	List<String> eleTextList = new ArrayList<String>();
		
		for (int i=0; i<=level1List-1; i++) {
			String text = menuLevel1List.get(i).getText();
			act.moveToElement(menuLevel1List.get(i)).perform();
			List<WebElement> menuLevel2List = driver.findElements(By.xpath("(//div[@class='CategoryMenu___StyledMenuItems-sc-d3svbp-4 fpskRu']/nav/ul)[2]/li"));
			int level2List = menuLevel2List.size();
			System.out.println("Total no. of sub menu links in " + text + "is :"+ level2List);
			
			for(int j=0; j<=level2List-1; j++) {
				String menu2Text = menuLevel2List.get(j).getText();
				System.out.println("The item number "+ (j+1) +" in "+ text +" is :"+ menu2Text);
				act.moveToElement(menuLevel2List.get(j)).perform();
				List<WebElement> menuLevel3List = driver.findElements(By.xpath("(//div[@class='CategoryMenu___StyledMenuItems-sc-d3svbp-4 fpskRu']/nav/ul)[3]/li"));
				int level3List=menuLevel3List.size();
				System.out.println("Total no. of sub menu links in " + menu2Text + "is :"+ level3List);
				System.out.println("The list of items in "+ menu2Text +"is :");
				for(int k=0; k<=level3List-1; k++) {
					String menu3Text = menuLevel3List.get(k).getText();	
					System.out.println((k+1) + ". " + menu3Text );
				}
				
			}
			
		}
	}
		
		
	}


