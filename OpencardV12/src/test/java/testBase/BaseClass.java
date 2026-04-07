package testBase;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.lang.System.Logger;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.apache.logging.log4j.LogManager;

public class BaseClass {
	public WebDriver driver;
	public Logger logger;
	public Properties p;
	@BeforeClass(groups={"sanity","regression","Master"})
	@Parameters({"os","browser"})
	public void setup(String os,String browser) throws Throwable
	{ 
		FileReader file = new FileReader("D:\\Automation_Practice\\OpencardV12\\src\\test\\resources\\config.properties");
		p= new Properties();
		p.load(file);
		
		switch(browser.toLowerCase())
		{
		case "chrome":driver= new ChromeDriver();break;
		case "edge":driver= new EdgeDriver();break;
		case "firefox":driver= new FirefoxDriver();break;
		default:System.out.println("default browser");
		
		}
		//logger = java.util.logging.LogManager.getLogManager();
		
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get(p.getProperty("url"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	@AfterClass
	public void teaddown()
	{
		driver.close();
	}
	public String randomestring()
	{
		String generatedestring = RandomStringUtils.randomAlphabetic(5);
		return generatedestring;
	}
	public String randomnumber()
	{
		String generatednumber = RandomStringUtils.randomNumeric(10);
		return generatednumber;
	}
	public String randomealphanumeric()
	{
		String regestring = RandomStringUtils.randomAlphabetic(5);
		String randnumber = RandomStringUtils.randomNumeric(10);
		return(regestring+"@"+ randnumber);
	}

}
