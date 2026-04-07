package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage  extends BasePage{
	//constractor
	public LoginPage(WebDriver driver)
	{
		super(driver);
	}
     //locators
   @FindBy(xpath="//input[@id='input-email']")
   WebElement email_txt;
   @FindBy(xpath="//input[@id='input-password']")
   WebElement pwd_txt;
   @FindBy(xpath="//input[@value='Login']")
   WebElement login_btn;
   //Actions
   public void setemail(String email)
   {
	   email_txt.sendKeys(email);
   }
   public void setpassword(String pswd)
   {
	   pwd_txt.sendKeys(pswd);
   }
   public void clicklogin()
   {
	   login_btn.click();
   }
   
}
