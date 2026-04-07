package test;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handlingcheckbox {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://www.hyrtutorials.com/p/basic-controls.html");
		Thread.sleep(2000);
		//print all the checkbox items
		List<WebElement>all_boxes =driver.findElements(By.xpath("//input[@type='checkbox']"));
		System.out.println("Total checkbox item:"+all_boxes.size());
		WebElement element=driver.findElement(By.xpath("//input[@id='englishchbx']"));
		element.click();
		if (!element.isSelected()) {
			element.click();
		}
				
		/*select the all the checkbox items
		for(WebElement select_boxes:all_boxes)
		{
			select_boxes.click();
		}*/
		/*select multiple options
		for(WebElement select_boxes:all_boxes)
		{
			String value = select_boxes.getAttribute("id");
			if(select_boxes.equals("Hindi") || select_boxes.equals("Latin"))
			{
				select_boxes.click();
			}*/
			
			/*select Last Two option
		int totalcheckbox = all_boxes.size();
		for(int i=totalcheckbox-2;i<totalcheckbox;i++)
		{
			all_boxes.get(i).click();
	
		}*/
	}
	

}
