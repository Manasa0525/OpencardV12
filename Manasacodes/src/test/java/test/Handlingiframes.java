package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Handlingiframes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://www.hyrtutorials.com/p/frames-practice.html");
		driver.findElement(By.xpath("//input[@id='name']")).sendKeys("Test");
		//switch to Frame One
		driver.switchTo().frame("frm1");
		Select coursedropdown = new Select(driver.findElement(By.xpath("//select[@id='course']")));
		coursedropdown.selectByValue("java");
		//switch to main page
		driver.switchTo().defaultContent();
		//switch to frame Two
		driver.switchTo().frame("frm2");
		driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("Manu");
		//driver.close();
	
	}

}
