package MySeleniumSessions;

public class WaitConcept {

	public static void main(String[] args) throws InterruptedException {
		
		//wait - sync between the application and script
		
		Thread.sleep(10000);//static wait --> means once it is applied, its gonna pause the script for 10 secs.
		//ele is found in 2 secs.
		//we are wasting 8 secs here.
		
		//ele is found in 0 secs.
		//we are wasting 10 secs here.
		
		//1st problem:
		//if we use this in framework 100 times. then 10 * 100 times we have to wait
		//Overall performance of the execution will takes time. it will be impacted badly.
		
		//2nd problem:
		Thread.sleep(3000);
		//ele is found in 7 secs.
		//then we will get exception. program failed.
		
		Thread.sleep(10000);
		//ele is found in 2 secs. we never know for where ele is coming.
		//again wasting 8 secs here.
		
		//This is not good approach
		
		//Thread is a class coming from java. not from Se.
		
		//Selenium wait --> dynamic wait
		//1. Implicitly wait
		//2. Explicit wait
				//2.a: WebDriverWait
				//2.b: FluentWait --> is also called Explicit Wait
		
		//Wait/timeout = 10 secs
		//Ele is found in 2 secs --> click
		//Consuming only 2 secs not 10 secs.
		//rest of the 8 secs is ignored.
		
		//Ele is found in 0 secs --> click
		//rest of the 10 secs is ignored.
		
		//Ele is found in 12 secs 
		//It waits for the 10 secs then it will throw the exception
		
		
		
	}

}
