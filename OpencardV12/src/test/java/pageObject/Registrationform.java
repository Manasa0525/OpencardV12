package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class Registrationform  extends BasePage{
	//constructor
	 public Registrationform(WebDriver driver)
	 {
		 //super--- ref to calling the constructor of the parent class
		 super(driver);
	 }
	 //Locators
	 //First Name
	 @FindBy(xpath="//input[@id='input-firstname']")
	 WebElement txt_fname;
	 //Last Name+++ 
	 @FindBy(xpath="//input[@id='input-lastname']")
	 WebElement txt_lname;
	 //email
	 @FindBy(xpath="//input[@id='input-email']")
	 WebElement txt_email;
	 //Telephone
	 @FindBy(xpath="//input[@id='input-telephone']")
	 WebElement txt_telphne;
	 //Password
	 @FindBy(xpath="//input[@id='input-password']")
	 WebElement txt_pwd;
	// confirm Password
	 @FindBy(xpath="//input[@id='input-confirm']")
	 WebElement txt_cfmpwd;
	 //Newsletter
	 @FindBy(xpath="//input[@name='newsletter' and @value='1']")
	 WebElement btn_newsltr;
	 //privacy policy
	 @FindBy(xpath="//input[@name='agree']")
	 WebElement policy_btn;
	 //continue button
	 @FindBy(xpath="//input[@value='Continue']")
	 WebElement continue_btn;
	 @FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
	 WebElement confimmessage;
	 
	 //Method 
	 public void setFirstname(String fname)
	 {
		 txt_fname.sendKeys(fname);
	 }
	 public void setlastname(String lname)
	 {
		 txt_lname.sendKeys(lname);
	 }
	 public void setemail(String email)
	 {
		 txt_email.sendKeys(email);
	 }
	 public void settelephone(String number )
	 {
		 txt_telphne.sendKeys(number);
	 }
	 public void setpassword(String pwd)
	 {
		 txt_pwd.sendKeys(pwd);
	 }
	 public void setconfirmpassword(String confmpwd)
	 {
		 txt_cfmpwd.sendKeys(confmpwd);
	 }
	 
	 public void newletter()
	 {
		 btn_newsltr.click();
	 }
	 public void policybtn()
	 {
		 policy_btn.click();
	 }
	 public void continuebtn()
	 {
		 continue_btn.click();
	 }
	 public String message()
	 {
		 try {
			 return(confimmessage.getText());
		 }catch(Exception e) {
			 return(confimmessage.getText());
		 }
		 
	 }

}
