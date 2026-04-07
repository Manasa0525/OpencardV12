package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class WebelementsMethods {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		Thread.sleep(1000);
		//sendkeys--> This method used to pass the text into textbox/input box
		WebElement user_name= driver.findElement(By.id("username"));
		user_name.sendKeys("student"); 
		//clear()-> This method is used to clear the existing text
		//user_name.clear();
		//System.out.println("username is removed");
		WebElement pass_word = driver.findElement(By.id("password"));
		pass_word.sendKeys("Password123");
		//click method is used to click the elements like buttons, links, checkboxe
		driver.findElement(By.id("submit")).click();
		driver.close(); 

	}

}
