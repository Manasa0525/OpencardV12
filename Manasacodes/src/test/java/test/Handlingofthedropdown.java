package test;

import java.util.Iterator;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Handlingofthedropdown {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://testautomationpractice.blogspot.com/");
		WebElement country_dropdown = driver.findElement(By.xpath("//select[@id='country']"));
		Select element = new Select(country_dropdown);
		Thread.sleep(1000);
		//select the value from the dropdown by using the selectbyvisibletext()
		//element.selectByVisibleText("India");
		// select the element based on index
		//check dropdown is single or multiselection
		boolean value = element.isMultiple();
		System.out.println("Is Multiple Dropdown: " + value);
		//print the items in dropdown 
		List<WebElement>dropdown = element.getOptions();
		for(WebElement items:dropdown)
		{
			System.out.println("collection of items:"+items.getText());
		}
		
		driver.close();

	}

}
