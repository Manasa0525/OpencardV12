package test;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Autosugestdropdown {

	public static void main(String[] args) {

		        WebDriver driver = new ChromeDriver();
		        driver.manage().window().maximize();
		        driver.get("https://www.google.com");

		        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		        // Enter search text
		        driver.findElement(By.name("q")).sendKeys("Selenium");

		        // Wait for suggestions to appear
		        wait.until(ExpectedConditions
		                .visibilityOfElementLocated(By.xpath("//ul[@role='listbox']//li")));

		        // Capture all suggestions
		        List<WebElement> suggestions =
		                driver.findElements(By.xpath("//ul[@role='listbox']//li"));

		        System.out.println("Total Suggestions: " + suggestions.size());

		        // Print all suggestions
		        for (WebElement suggestion : suggestions) {
		            System.out.println(suggestion.getText());
		        }

		        // Select specific suggestion
		        for (WebElement suggestion : suggestions) {
		            if (suggestion.getText().equalsIgnoreCase("selenium webdriver")) {
		                suggestion.click();
		                break;
		            }
		        }

		        driver.quit();
		    }
		}


