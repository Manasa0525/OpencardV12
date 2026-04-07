package test;

import java.time.Duration;
import java.time.Instant;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class pageloadout {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		Instant starttime = Instant.now();
		System.out.println("start time :"+starttime.toString());
		driver.get("https://www.hyrtutorials.com/");
		Instant endtime = Instant.now();
		System.out.println("endtime :"+endtime.toString());
		Duration duration = Duration.between(starttime, endtime);
		System.out.println("duration is :"+duration);
		driver.close();
	}

}
