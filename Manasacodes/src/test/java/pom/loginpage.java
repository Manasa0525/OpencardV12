package pom;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import junit.framework.Assert;

public class loginpage {
	WebDriver driver;
	@BeforeClass
	public void setup() throws Throwable
	{
		driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

	}
	@Test
	public void testlogin()
	{
		Logintest ln= new Logintest(driver);
		ln.enterusername("Admin");
		ln.enterpassword("admin123");
		ln.loginbtn();
		Assert.assertEquals(driver.getTitle(),"OrangeHRM");
		
	}
	public void Teardown() 
	{
		driver.close();
	}

}
