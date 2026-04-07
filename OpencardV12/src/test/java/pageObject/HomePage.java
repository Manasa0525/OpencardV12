package pageObject;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage extends BasePage {
	WebDriverWait wait;
	//constructor
	public HomePage(WebDriver driver)
	{
		super(driver);
	}

	//Locators 
	@FindBy(xpath="//span[normalize-space()='My Account']") 
	WebElement Myaccount_btn;
	@FindBy(xpath="(//a[normalize-space()='Register'])[1]")  
	WebElement registor_btn;
	@FindBy(xpath="(//a[normalize-space()='Login'])[1]")
	WebElement login_btn;
	
	//Actions 
	public void clickmyaccountbtn()
	{
		Myaccount_btn.click();
	
	}
	public void clickregistorbtn()
	{
		registor_btn.click();
		
	}
	public void clickloginbtn()
	{
		login_btn.click();
	}
}
