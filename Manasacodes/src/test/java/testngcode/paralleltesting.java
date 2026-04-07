package testngcode;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.beust.jcommander.Parameter;

import junit.framework.Assert;

public class paralleltesting {
	WebDriver driver;
	@BeforeClass
	@Parameters({"browser"})
	void Setup(String br) throws Throwable 
	{
		switch(br) {
		case"chrome":driver= new ChromeDriver();break;
		case "edge" : driver = new EdgeDriver();break;
		case "firefox" :driver = new FirefoxDriver();break;
		default :System.out.println("Invalid browser");return;
		}
		
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(5000);
	}
	
	@Test(priority=1)
	void testlogo()
	{
		boolean status = driver.findElement(By.xpath("//div[@class='orangehrm-login-branding']")).isDisplayed();
		Assert.assertEquals(status,true);
	}
	@Test(priority=2)
	 void testtitle()
	 {
		 Assert.assertEquals(driver.getTitle(), "OrangeHRM");
	 }
	@Test(priority=3)
	void pageurl()
	{
		Assert.assertEquals(driver.getCurrentUrl(), "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	@AfterClass
	 void teardown() 
	 {
		 driver.close();
	 }
 
}
