package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Naviagationmethods {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		//Open the url in a browser
		driver.navigate().to("https://www.google.com/");
		Thread.sleep(2000);
		System.out.println("Current Page: " + driver.getTitle());
		driver.navigate().to("https://www.facebook.com");
	    Thread.sleep(2000);
	    System.out.println("Current Page: " + driver.getTitle());
		//forward 
		driver.navigate().forward();
		System.out.println("Clicked on forward button facebook page opened:"+driver.getTitle());
		driver.navigate().back();
		System.out.println("clicked on back button redirected to facebook: " + driver.getTitle());
		driver.navigate().refresh();
		System.out.println("page refreshed");
		driver.quit();
		  	

	}

}
