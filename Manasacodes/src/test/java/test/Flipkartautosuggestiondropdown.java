package test;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Flipkartautosuggestiondropdown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.hdfc.bank.in/");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 //click on dropdown_dropdown 1
		driver.findElement(By.xpath("//div[@class='selector-wraplist productType option-box']")).click();
		List<WebElement>product_items= driver.findElements(By.xpath("//div[contains(@class,'productType')]//li"));
		System.out.println("no of item:"+product_items.size());
		for(WebElement list_items : product_items)
		{
			if(list_items.getText().equals("accounts"))
			{
				list_items.click();
				break;
			}
		}
		//click on  dropdown 2
		driver.findElement(By.xpath("//div[@class='selector-wraplist products option-box']//div[@role='button']")).click();
		List<WebElement>product_items2= driver.findElements(By.xpath("//div[@class='selector-wraplist productType option-box']//li"));
		System.out.println("no of item:"+product_items2.size());
		for(WebElement list_proditems : product_items2)
		{
			if(list_proditems.getText().equals("current accounts"))
			{
				list_proditems.click();
				break;
			}
		}
		driver.close();




	}

}
