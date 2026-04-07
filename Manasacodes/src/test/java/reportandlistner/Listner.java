package reportandlistner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import junit.framework.Assert;

public class Listner {
	WebDriver driver;
@BeforeClass
void setup() throws Throwable
{
	driver= new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().deleteAllCookies();
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	Thread.sleep(3000);
	
}
@Test()
void login()
{
	driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
	driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
	driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
}
@Test(priority = 1)
void logo()
{
	boolean status = driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
	Assert.assertEquals(status, true);
}
@Test(priority=2)
void testappurl()
{
	Assert.assertEquals(driver.getCurrentUrl(), "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
}
@Test(priority=3,dependsOnMethods = {"testappurl"})
void testhomepagetitle()
{
	Assert.assertEquals(driver.getTitle(), "OrangeHRM");
}
@AfterClass
void logout()
{
	driver.close();
}


}
