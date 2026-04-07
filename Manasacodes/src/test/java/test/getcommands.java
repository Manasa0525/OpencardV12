package test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class getcommands {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		//This method used to launch URL in a browser which is opening by selenium
		driver.get("https://www.google.com/");
		Thread.sleep(2000);
		// Get Title()---> It return the title of the page which is current loaded by selenium
		String page_title = driver.getTitle();
		System.out.println("The title of the page :"+page_title.length());
		//Getcurrenturl()--> It return the complete the url of the page of the currently loaded by selenium
		String get_currenturl = driver.getCurrentUrl();
		System.out.println("The current page Url is :"+get_currenturl.length());
		//getattribute()--->It writen any element property value to an element in the webpage
		String get_Attribute = driver.findElement(By.linkText("Gmail")).getAttribute("href");
		System.out.println("get_Attribute");
		driver.close();

	}
 
}
