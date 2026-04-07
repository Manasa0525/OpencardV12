package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class deleteselectmethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://grotechminds.com/multiple-select/");
		WebElement dropdown = driver.findElement(By.id("automobiles"));
		Select sel = new Select(dropdown);
		boolean value = sel.isMultiple();
		System.out.println("multiselection dropdown:"+value); 
		sel.selectByIndex(0);
		sel.selectByValue("sedan");
		sel.selectByVisibleText("Hatchback");
		sel.selectByIndex(3);
		WebElement check=sel.getFirstSelectedOption();
		System.out.println("firstselectedoption:"+check);
		sel.deselectAll();
		driver.close();
		
	}

}
