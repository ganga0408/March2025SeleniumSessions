package MySeleniumSessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AuthPopUpHandle {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
		//This is not JS pop up because it has 2 text fields and no ok and cancel buttons.
		//This is authentication pop up. we have to handle these differently.
		//We can't switch driver to alert pop up and enter the username, pwd and signin. Becoz this is not JS pop up.
		//we can not inspect anything. There is no HTML DOM.
		
		//There is a hack: within the url we have to supply username & pwd.
		//The problem with this is if the pwd contains '@' symbol then  it will not work. becoz in url 2 '@'s are not allowed.
		//Make sure in username and pwd don't provide '@'.
		
		String username = "admin";
		String password = "admin";
		
		
		driver.get("https://" + username +":"+ password + "@the-internet.herokuapp.com/basic_auth");
		
		//There is a solution for that if pwd has '@'.
		//We will cover this topic later.
		//Se 4.x: HasAuthenticate : discuss later.
		//When we handle with HasAuthentication then we can handle '@' in pwds.

	}

}
