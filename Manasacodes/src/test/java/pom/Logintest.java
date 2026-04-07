package pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Logintest {
	WebDriver driver; 
	//constractor 
	Logintest(WebDriver driver)
	{
		this.driver=driver;
	}
	//locator
	By Username = By.xpath("//input[@placeholder='Username']");
	By Password = By.xpath("//input[@placeholder='Password']");
	By Loginbtn = By.xpath("//button[normalize-space()='Login']");
	//Actions 
	public void enterusername(String name)
	{
		driver.findElement(Username).sendKeys(name);
	}
	public void enterpassword(String pwd)
	{
		driver.findElement(Password).sendKeys(pwd);
	}
	public void loginbtn( )
	{
		driver.findElement(Username).click();
	}
}
