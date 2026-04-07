package test;

import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Multiselectiondropdown {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://testautomationcentral.com/demo/dropdown.html");
		Thread.sleep(2000);
		//click on dropdown 
		WebElement listbox = driver.findElement(By.xpath("//select[@class='form-multiselect block w-full mt-1']"));
		Select element = new Select(listbox);
		boolean value = element.isMultiple();
		System.out.println("Is dropdown is multi selection:"+value);
		/*List<WebElement>dox=element.getOptions();
		for(WebElement items:dox )
		{
			System.out.println("list of items:"+items.getText());
		}*/
		element.selectByVisibleText("(//option[@value='option1'][normalize-space()='Option 1'])[2]");
		element.selectByVisibleText("(//option[@value='option1'][normalize-space()='Option 2'])[2]");
		
		driver.close();
		
		

	}

}
